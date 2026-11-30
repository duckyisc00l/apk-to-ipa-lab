#!/usr/bin/env python3
"""Download the newest PC build of a free game.
usage: fetch.py <github repo/release url | itch.io game url> <out dir>
Writes <out>/files/<one file> and <out>/pc-info.json. Needs gh (GH_TOKEN) for GitHub urls.
Prints the chosen file path on the last line."""
import json, os, re, subprocess, sys, urllib.parse, shutil
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from pick import best

url, out = sys.argv[1].strip().rstrip('/'), sys.argv[2]
os.makedirs(out + '/files', exist_ok=True)
host = urllib.parse.urlparse(url).netloc.lower()
info = {'source_url': url}

def sh(*a, **k): return subprocess.run(a, check=True, capture_output=True, text=True, **k).stdout

if host in ('github.com', 'www.github.com'):
    parts = urllib.parse.urlparse(url).path.strip('/').split('/')
    owner, repo = parts[0], re.sub(r'\.git$', '', parts[1])
    info.update(kind='github', repo=f'{owner}/{repo}')
    meta = json.loads(sh('gh', 'api', f'repos/{owner}/{repo}'))
    info['licence'] = (meta.get('license') or {}).get('spdx_id'); info['description'] = meta.get('description')
    if len(parts) >= 5 and parts[2] == 'releases' and parts[3] == 'tag':
        rels = [json.loads(sh('gh', 'api', f'repos/{owner}/{repo}/releases/tags/{parts[4]}'))]
    else:
        rels = json.loads(sh('gh', 'api', f'repos/{owner}/{repo}/releases?per_page=15'))
    rels = [r for r in rels if not r.get('draft')]
    # newest first; skip pre-releases unless nothing else has a PC build
    for allow_pre in (False, True):
        for r in rels:
            if r.get('prerelease') and not allow_pre: continue
            ranked = best([a['name'] for a in r['assets']])
            if ranked:
                info.update(release=r['tag_name'], published=r.get('published_at'), prerelease=r.get('prerelease'),
                            assets_seen=[a['name'] for a in r['assets']], ranking=ranked)
                a = next(x for x in r['assets'] if x['name'] == ranked[0][1])
                fn = out + '/files/' + re.sub(r'[^A-Za-z0-9._-]', '_', a['name'])
                with open(fn, 'wb') as f:
                    f.write(subprocess.run(['gh', 'api', '-H', 'Accept: application/octet-stream', f'repos/{owner}/{repo}/releases/assets/{a["id"]}'], check=True, capture_output=True).stdout)
                info['chosen'] = a['name']; info['file'] = fn
                break
        if 'file' in info: break
    if 'file' not in info:
        info['error'] = 'no Windows/Linux build among the release assets of ' + ', '.join(r['tag_name'] for r in rels[:5])
elif host.endswith('.itch.io'):
    info['kind'] = 'itch'
    env = dict(os.environ, ITCH_PICK='1')
    here = os.path.dirname(os.path.abspath(__file__))
    subprocess.run([sys.executable, here + '/../itch/fetch.py', url, out + '/itch'], check=False, env=env, stdout=sys.stderr)
    ij = json.load(open(out + '/itch/info.json')) if os.path.exists(out + '/itch/info.json') else {}
    info['title'] = ij.get('title'); info['table'] = ij.get('table'); info['price'] = ij.get('price')
    info['uploads_seen'] = ij.get('uploads_on_page') or ij.get('uploads_on_download_page')
    dl = ij.get('downloads') or []
    if dl:
        d = dl[0]; fn = out + '/files/' + os.path.basename(d['path']); shutil.move(d['path'], fn)
        info.update(chosen=d['name'], file=fn)
    else:
        info['error'] = 'nothing downloaded; errors: ' + json.dumps(ij.get('errors'))[:500]
else:
    info['error'] = 'only github.com and *.itch.io urls are supported'

if info.get('file'):
    info['bytes'] = os.path.getsize(info['file'])
    info['file_type'] = sh('file', '-b', info['file']).strip()
    info['sha256'] = sh('sha256sum', info['file']).split()[0]
    with open(info['file'], 'rb') as f: head = f.read(64).lstrip().lower()
    if head.startswith((b'<!doctype', b'<html')): info['error'] = 'got an html page, not a game file'
json.dump(info, open(out + '/pc-info.json', 'w'), indent=1)
print(json.dumps({k: v for k, v in info.items() if k not in ('table',)}, indent=1), file=sys.stderr)
if info.get('error'): sys.exit(1)
print(info['file'])
