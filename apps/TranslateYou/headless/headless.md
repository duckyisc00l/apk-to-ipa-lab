SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.speech.SpeechRecognizer.isRecognitionAvailable()

## Exploring (taps on the app's screens)
- tap 'Enter text' -> nothing changed; keyboard came up, typed text didn't show
- tap 'Auto' -> opened a dialog
- tap 'English' -> the screen changed
- tap 'Translate You' -> nothing changed
- tap 'TRANSLATION ENGINE' -> nothing changed
- tap 'Selected engine' -> opened a menu or pop-up
- tap 'Mozhi' -> nothing changed
- tap 'Instance' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 25.1 ms, worst 58.8 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.bnyro.translate density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/engine: Mozhi
I/OkHttp: --> GET https://mozhi.aryak.me/api/target_languages/?engine=google
I/OkHttp: --> END GET
droid-missing: android.speech.SpeechRecognizer.isRecognitionAvailable()
bench: keyboard up for r6 (input type 0x28001, action 6)
bench: keyboard up for r6 (input type 0x28001, action 6)
I/OkHttp: <-- 200 OK https://mozhi.aryak.me/api/target_languages/?engine=google (1064ms)
I/OkHttp: Access-Control-Allow-Origin: *
I/OkHttp: Alt-Svc: h3=":443"; ma=2592000
I/OkHttp: Content-Security-Policy: default-src 'self'; style-src 'self' 'unsafe-inline'; img-src 'self' data:; font-src 'self'; script-src 'self' 'unsafe-inline'; frame-ancestors 'self'; form-action 'self'; base-uri 'self'; connect-src 'self';
I/OkHttp: Content-Type: application/json; charset=utf-8
I/OkHttp: Date: Tue, 22 Dec 2026 14:01:19 GMT
I/OkHttp: Referrer-Policy: no-referrer
I/OkHttp: Strict-Transport-Security: max-age=31536000; includeSubDomains; preload
I/OkHttp: Vary: Accept-Encoding
I/OkHttp: Via: 1.1 Caddy
I/OkHttp: X-Content-Type-Options: nosniff
I/OkHttp: X-Frame-Options: SAMEORIGIN
I/OkHttp: X-Xss-Protection: 1; mode=block
I/OkHttp: 
I/OkHttp: [{"Name":"Abkhaz","Id":"ab"},{"Name":"Acehnese","Id":"ace"},{"Name":"Acholi","Id":"ach"},{"Name":"Afar","Id":"aa"},{"Name":"Afrikaans","Id":"af"},{"Name":"Albanian","Id":"sq"},{"Name":"Alur","Id":"alz"},{"Name":"Amharic","Id":"am"},{"Name":"Arabic","Id":"ar"},{"Name":"Armenian","Id":"hy"},{"Name":"Assamese","Id":"as"},{"Name":"Avar","Id":"av"},{"Name":"Awadhi","Id":"awa"},{"Name":"Aymara","Id":"ay"},{"Name":"Azerbaijani","Id":"az"},{"Name":"Balinese","Id":"ban"},{"Name":"Baluchi","Id":"bal"},{"Name":"Bambara","Id":"bm"},{"Name":"Baoulé","Id":"bci"},{"Name":"Bashkir","Id":"ba"},{"Name":"Basque","Id":"eu"},{"Name":"Batak Karo","Id":"btx"},{"Name":"Batak Simalungun","Id":"bts"},{"Name":"Batak Toba","Id":"bbc"},{"Name":"Belarusian","Id":"be"},{"Name":"Bemba","Id":"bem"},{"Name":"Bengali","Id":"bn"},{"Name":"Betawi","Id":"bew"},{"Name":"Bhojpuri","Id":"bho"},{"Name":"Bikol","Id":"bik"},{"Name":"Bosnian","Id":"bs"},{"Name":"Breton","Id":"br"},{"Name":"Bulgarian","Id":"bg"},{"Name":"Buryat","Id":"bua"},{"Name":"Cantonese","Id":"yue"},{"Name":"Catalan","Id":"ca"},{"Name":"Cebuano","Id":"ceb"},{"Name":"Chamorro","Id":"ch"},{"Name":"Chechen","Id":"ce"},{"Name":"Chichewa","Id":"ny"},{"Name":"Chinese (Simplified)","Id":"zh-CN"},{"Name":"Chinese (Traditional)","Id":"zh-TW"},{"Name":"Chuukese","Id":"chk"},{"Name":"Chuvash","Id":"cv"},{"Name":"Corsican","Id":"co"},{"Name":"Crimean Tatar (Cyrillic)","Id":"crh"},{"Name":"Crimean Tatar (Latin)","Id":"crh-Latn"},{"Name":"Croatian","Id":"hr"},{"Name":"Czech","Id":"cs"},{"Name":"Danish","Id":"da"},{"Name":"Dari","Id":"fa-AF"},{"Name":"Dhivehi","Id":"dv"},{"Name":"Dinka","Id":"din"},{"Name":"Dogri","Id":"doi"},{"Name":"Dombe","Id":"dov"},{"Name":"Dutch","Id":"nl"},{"Name":"Dyula","Id":"dyu"},{"Name":"Dzongkha","Id":"dz"},{"Name":"English","Id":"en"},{"Name":"Esperanto","Id":"eo"},{"Name":"Estonian","Id":"et"},{"Name":"Ewe","Id":"ee"},{"Name":"Faroese","Id":"fo"},{"Name":"Fijian","Id":"fj"},{"Name":"Filipino","Id":"tl"},{"Name":"Finnish","Id":"fi"},{"Name":"Fon","Id":"fon"},{"Name":"French","Id":"fr"},{"Name":"French (Canada)","Id":"fr-CA"},{"Name":"Frisian","Id":"fy"},{"Name":"Friulian","Id":"fur"},{"Name":"Fulani","Id":"ff"},{"Name":"Ga","Id":"gaa"},{"Name":"Galician","Id":"gl"},{"Name":"Georgian","Id":"ka"},{"Name":"German","Id":"de"},{"Name":"Greek","Id":"el"},{"Name":"Guarani","Id":"gn"},{"Name":"Gujarati","Id":"gu"},{"Name":"Haitian Creole","Id":"ht"},{"Name":"Hakha Chin","Id":"cnh"},{"Name":"Hausa","Id":"ha"},{"Name":"Hawaiian","Id":"haw"},{"Name":"Hebrew","Id":"iw"},{"Name":"Hiligaynon","Id":"hil"},{"Name":"Hindi","Id":"hi"},{"Name":"Hmong","Id":"hmn"},{"Name":"Hungarian","Id":"hu"},{"Name":"Hunsrik","Id":"hrx"},{"Name":"Iban","Id":"iba"},{"Name":"Icelandic","Id":"is"},{"Name":"Igbo","Id":"ig"},{"Name":"Ilocano","Id":"ilo"},{"Name":"Indonesian","Id":"id"},{"Name":"Inuktut (Latin)","Id":"iu-Latn"},{"Name":"Inuktut (Syllabics)","Id":"iu"},{"Name":"Irish","Id":"ga"},{"Name":"Italian","Id":"it"},{"Name":"Jamaican Patois","Id":"jam"},{"Name":"Japanese","Id":"ja"},{"Name":"Javanese","Id":"jw"},{"Name":"Jingpo","Id":"kac"},{"Name":"Kalaallisut","Id":"kl"},{"Name":"Kannada","Id":"kn"},{"Name":"Kanuri","Id":"kr"},{"Name":"Kapampangan","Id":"pam"},{"Name":"Kazakh","Id":"kk"},{"Name":"Khasi","Id":"kha"},{"Name":"Khmer","Id":"km"},{"Name":"Kiga","Id":"cgg"},{"Name":"Kikongo","Id":"kg"},{"Name":"Kinyarwanda","Id":"rw"},{"Name":"Kituba","Id":"ktu"},{"Name":"Kokborok","Id":"trp"},{"Name":"Komi","Id":"kv"},{"Name":"Konkani","Id":"gom"},{"Name":"Korean","Id":"ko"},{"Name":"Krio","Id":"kri"},{"Name":"Kurdish (Kurmanji)","Id":"ku"},{"Name":"Kurdish (Sorani)","Id":"ckb"},{"Name":"Kyrgyz","Id":"ky"},{"Name":"Lao","Id":"lo"},{"Name":"Latgalian","Id":"ltg"},{"Name":"Latin","Id":"la"},{"Name":"Latvian","Id":"lv"},{"Name":"Ligurian","Id":"lij"},{"Name":"Limburgish","Id":"li"},{"Name":"Lingala","Id":"ln"},{"Name":"Lithuanian","Id":"lt"},{"Name":"Lombard","Id":"lmo"},{"Name":"Luganda","Id":"lg"},{"Name":"Luo","Id":"luo"},{"Name":"Luxembourgish","Id":"lb"},{"Name":"Macedonian","Id":"mk"},{"Name":"Madurese","Id":"mad"},{"Name":"Maithili","Id":"mai"},{"Name":"Makassar","Id":"mak"},{"Name":"Malagasy","Id":"mg"},{"Name":"Malay","Id":"ms"},{"Name":"Malay (Jawi)","Id":"ms-Arab"},{"Name":"Malayalam","Id":"ml"},{"Name":"Maltese","Id":"mt"},{"Name":"Mam","Id":"mam"},{"Name":"Manx","Id":"gv"},{"Name":"Maori","Id":"mi"},{"Name":"Marathi","Id":"mr"},{"Name":"Marshallese","Id":"mh"},{"Name":"Marwadi","Id":"mwr"},{"Name":"Mauritian Creole","Id":"mfe"},{"Name":"Meadow Mari","Id":"chm"},{"Name":"Meiteilon (Manipuri)","Id":"mni-Mtei"},{"Name":"Minang","Id":"min"},{"Name":"Mizo","Id":"lus"},{"Name":"Mongolian","Id":"mn"},{"Name":"Myanmar (Burmese)","Id":"my"},{"Name":"Nahuatl (Eastern Huasteca)","Id":"nhe"},{"Name":"Ndau","Id":"ndc-ZW"},{"Name":"Ndebele (South)","Id":"nr"},{"Name":"Nepalbhasa (Newari)","Id":"new"},{"Name":"Nepali","Id":"ne"},{"Name":"NKo","Id":"bm-Nkoo"},{"Name":"Norwegian","Id":"no"},{"Name":"Nuer","Id":"nus"},{"Name":"Occitan","Id":"oc"},{"Name":"Odia (Oriya)","Id":"or"},{"Name":"Oromo","Id":"om"},{"Name":"Ossetian","Id":"os"},{"Name":"Pangasinan","Id":"pag"},{"Name":"Papiamento","Id":"pap"},{"Name":"Pashto","Id":"ps"},{"Name":"Persian","Id":"fa"},{"Name":"Polish","Id":"pl"},{"Name":"Portuguese (Brazil)","Id":"pt"},{"Name":"Portuguese (Portugal)","Id":"pt-PT"},{"Name":"Punjabi (Gurmukhi)","Id":"pa"},{"Name":"Punjabi (Shahmukhi)","Id":"pa-Arab"},{"Name":"Quechua","Id":"qu"},{"Name":"Qʼeqchiʼ","Id":"kek"},{"Name":"Romani","Id":"rom"},{"Name":"Romanian","Id":"ro"},{"Name":"Rundi","Id":"rn"},{"Name":"Russian","Id":"ru"},{"Name":"Sami (North)","Id":"se"},{"Name":"Samoan","Id":"sm"},{"Name":"Sango","Id":"sg"},{"Name":"Sanskrit","Id":"sa"},{"Name":"Santali (Latin)","Id":"sat-Latn"},{"Name":"Santali (Ol Chiki)","Id":"sat"},{"Name":"Scots Gaelic","Id":"gd"},{"Name":"Sepedi","Id":"nso"},{"Name":"Serbian","Id":"sr"},{"Name":"Sesotho","Id":"st"},{"Name":"Seychellois Creole","Id":"crs"},{"Name":"Shan","Id":"shn"},{"Name":"Shona","Id":"sn"},{"Name":"Sicilian","Id":"scn"},{"Name":"Silesian","Id":"szl"},{"Name":"Sindhi","Id":"sd"},{"Name":"Sinhala","Id":"si"},{"Name":"Slovak","Id":"sk"},{"Name":"Slovenian","Id":"sl"},{"Name":"Somali","Id":"so"},{"Name":"Spanish","Id":"es"},{"Name":"Sundanese","Id":"su"},{"Name":"Susu","Id":"sus"},{"Name":"Swahili","Id":"sw"},{"Name":"Swati","Id":"ss"},{"Name":"Swedish","Id":"sv"},{"Name":"Tahitian","Id":"ty"},{"Name":"Tajik","Id":"tg"},{"Name":"Tamazight","Id":"ber-Latn"},{"Name":"Tamazight (Tifinagh)","Id":"ber"},{"Name":"Tamil","Id":"ta"},{"Name":"Tatar","Id":"tt"},{"Name":"Telugu","Id":"te"},{"Name":"Tetum","Id":"tet"},{"Name":"Thai","Id":"th"},{"Name":"Tibetan","Id":"bo"},{"Name":"Tigrinya","Id":"ti"},{"Name":"Tiv","Id":"tiv"},{"Name":"Tok Pisin","Id":"tpi"},{"Name":"Tongan","Id":"to"},{"Name":"Tshiluba","Id":"lua"},{"Name":"Tsonga","Id":"ts"},{"Name":"Tswana","Id":"tn"},{"Name":"Tulu","Id":"tcy"},{"Name":"Tumbuka","Id":"tum"},{"Name":"Turkish","Id":"tr"},{"Name":"Turkmen","Id":"tk"},{"Name":"Tuvan","Id":"tyv"},{"Name":"Twi","Id":"ak"},{"Name":"Udmurt","Id":"udm"},{"Name":"Ukrainian","Id":"uk"},{"Name":"Urdu","Id":"ur"},{"Name":"Uyghur","Id":"ug"},{"Name":"Uzbek","Id":"uz"},{"Name":"Venda","Id":"ve"},{"Name":"Venetian","Id":"vec"},{"Name":"Vietnamese","Id":"vi"},{"Name":"Waray","Id":"war"},{"Name":"Welsh","Id":"cy"},{"Name":"Wolof","Id":"wo"},{"Name":"Xhosa","Id":"xh"},{"Name":"Yakut","Id":"sah"},{"Name":"Yiddish","Id":"yi"},{"Name":"Yoruba","Id":"yo"},{"Name":"Yucatec Maya","Id":"yua"},{"Name":"Zapotec","Id":"zap"},{"Name":"Zulu","Id":"zu"}]
I/OkHttp: <-- END HTTP (1065ms, 7620-byte body)
D/languages by Mozhi: [Language(code=ab, name=Abkhaz), Language(code=ace, name=Acehnese), Language(code=ach, name=Acholi), Language(code=aa, name=Afar), Language(code=af, name=Afrikaans), Language(code=sq, name=Albanian), Language(code=alz, name=Alur), Language(code=am, name=Amharic), Language(code=ar, name=Arabic), Language(code=hy, name=Armenian), Language(code=as, name=Assamese), Language(code=av, name=Avar), Language(code=awa, name=Awadhi), Language(code=ay, name=Aymara), Language(code=az, name=Azerbaijani), Language(code=ban, name=Balinese), Language(code=bal, name=Baluchi), Language(code=bm, name=Bambara), Language(code=bci, name=Baoulé), Language(code=ba, name=Bashkir), Language(code=eu, name=Basque), Language(code=btx, name=Batak Karo), Language(code=bts, name=Batak Simalungun), Language(code=bbc, name=Batak Toba), Language(code=be, name=Belarusian), Language(code=bem, name=Bemba), Language(code=bn, name=Bengali), Language(code=bew, name=Betawi), Language(code=bho, name=Bhojpuri), Language(code=bik, name=Bikol), Language(code=bs, name=Bosnian), Language(code=br, name=Breton), Language(code=bg, name=Bulgarian), Language(code=bua, name=Buryat), Language(code=yue, name=Cantonese), Language(code=ca, name=Catalan), Language(code=ceb, name=Cebuano), Language(code=ch, name=Chamorro), Language(code=ce, name=Chechen), Language(code=ny, name=Chichewa), Language(code=zh-CN, name=Chinese (Simplified)), Language(code=zh-TW, name=Chinese (Traditional)), Language(code=chk, name=Chuukese), Language(code=cv, name=Chuvash), Language(code=co, name=Corsican), Language(code=crh, name=Crimean Tatar (Cyrillic)), Language(code=crh-Latn, name=Crimean Tatar (Latin)), Language(code=hr, name=Croatian), Language(code=cs, name=Czech), Language(code=da, name=Danish), Language(code=fa-AF, name=Dari), Language(code=dv, name=Dhivehi), Language(code=din, name=Dinka), Language(code=doi, name=Dogri), Language(code=dov, name=Dombe), Language(code=nl, name=Dutch), Language(code=dyu, name=Dyula), Language(code=dz, name=Dzongkha), Language(code=en, name=English), Language(code=eo, name=Esperanto), Language(code=et, name=Estonian), Language(code=ee, name=Ewe), Language(code=fo, name=Faroese), Language(code=fj, name=Fijian), Language(code=tl, name=Filipino), Language(code=fi, name=Finnish), Language(code=fon, name=Fon), Language(code=fr, name=French), Language(code=fr-CA, name=French (Canada)), Language(code=fy, name=Frisian), Language(code=fur, name=Friulian), Language(code=ff, name=Fulani), Language(code=gaa, name=Ga), Language(code=gl, name=Galician), Language(code=ka, name=Georgian), Language(code=de, name=German), Language(code=el, name=Greek), Language(code=gn, name=Guarani), Language(code=gu, name=Gujarati), Language(code=ht, name=Haitian Creole), Language(code=cnh, name=Hakha Chin), Language(code=ha, name=Hausa), Language(code=haw, name=Hawaiian), Language(code=iw, name=Hebrew), Language(code=hil, name=Hiligaynon), Language(code=hi, name=Hindi), Language(code=hmn, name=Hmong), Language(code=hu, name=Hungarian), Language(code=hrx, name=Hunsrik), Language(code=iba, name=Iban), Language(code=is, name=Icelandic), Language(code=ig, name=Igbo), Language(code=ilo, name=Ilocano), Language(code=id, name=Indonesian), Language(code=iu-Latn, name=Inuktut (Latin)), Language(code=iu, name=Inuktut (Syllabics)), Language(code=ga, name=Irish), Language(code=it, name=Italian), Language(code=jam, name=Jamaican Patois), Language(code=ja, name=Japanese), Language(code=jw, name=Javanese), Language(code=kac, name=Jingpo), Language(code=kl, name=Kalaallisut), Language(code=kn, name=Kannada), Language(code=kr, name=Kanuri), Language(code=pam, name=Kapampangan), Language(code=kk, name=Kazakh), Language(code=kha, name=Khasi), Language(code=km, name=Khmer), Language(code=cgg, name=Kiga), Language(code=kg, name=Kikongo), Language(code=rw, name=Kinyarwanda), Language(code=ktu, name=Kituba), Language(code=trp, name=Kokborok), Language(code=kv, name=Komi), Language(code=gom, name=Konkani), Language(code=ko, name=Korean), Language(code=kri, name=Krio), Language(code=ku, name=Kurdish (Kurmanji)), Language(code=ckb, name=Kurdish (Sorani)), Language(code=ky, name=Kyrgyz), Language(code=lo, name=Lao), Language(code=ltg, name=Latgalian), Language(code=la, name=Latin), Language(code=lv, name=Latvian), Language(code=lij, name=Ligurian), Language(code=li, name=Limburgish), Language(code=ln, name=Lingala), Language(code=lt, name=Lithuanian), Language(code=lmo, name=Lombard), Language(code=lg, name=Luganda), Language(code=luo, name=Luo), Language(code=lb, name=Luxembourgish), Language(code=mk, name=Macedonian), Language(code=mad, name=Madurese), Language(code=mai, name=Maithili), Language(code=mak, name=Makassar), Language(code=mg, name=Malagasy), Language(code=ms, name=Malay), Language(code=ms-Arab, name=Malay (Jawi)), Language(code=ml, name=Malayalam), Language(code=mt, name=Maltese), Language(code=mam, name=Mam), Language(code=gv, name=Manx), Language(code=mi, name=Maori), Language(code=mr, name=Marathi), Language(code=mh, name=Marshallese), Language(code=mwr, name=Marwadi), Language(code=mfe, name=Mauritian Creole), Language(code=chm, name=Meadow Mari), Language(code=mni-Mtei, name=Meiteilon (Manipuri)), Language(code=min, name=Minang), Language(code=lus, name=Mizo), Language(code=mn, name=Mongolian), Language(code=my, name=Myanmar (Burmese)), Language(code=bm-Nkoo, name=NKo), Language(code=nhe, name=Nahuatl (Eastern Huasteca)), Language(code=ndc-ZW, name=Ndau), Language(code=nr, name=Ndebele (South)), Language(code=new, name=Nepalbhasa (Newari)), Language(code=ne, name=Nepali), Language(code=no, name=Norwegian), Language(code=nus, name=Nuer), Language(code=oc, name=Occitan), Language(code=or, name=Odia (Oriya)), Language(code=om, name=Oromo), Language(code=os, name=Ossetian), Language(code=pag, name=Pangasinan), Language(code=pap, name=Papiamento), Language(code=ps, name=Pashto), Language(code=fa, name=Persian), Language(code=pl, name=Polish), Language(code=pt, name=Portuguese (Brazil)), Language(code=pt-PT, name=Portuguese (Portugal)), Language(code=pa, name=Punjabi (Gurmukhi)), Language(code=pa-Arab, name=Punjabi (Shahmukhi)), Language(code=qu, name=Quechua), Language(code=kek, name=Qʼeqchiʼ), Language(code=rom, name=Romani), Language(code=ro, name=Romanian), Language(code=rn, name=Rundi), Language(code=ru, name=Russian), Language(code=se, name=Sami (North)), Language(code=sm, name=Samoan), Language(code=sg, name=Sango), Language(code=sa, name=Sanskrit), Language(code=sat-Latn, name=Santali (Latin)), Language(code=sat, name=Santali (Ol Chiki)), Language(code=gd, name=Scots Gaelic), Language(code=nso, name=Sepedi), Language(code=sr, name=Serbian), Language(code=st, name=Sesotho), Language(code=crs, name=Seychellois Creole), Language(code=shn, name=Shan), Language(code=sn, name=Shona), Language(code=scn, name=Sicilian), Language(code=szl, name=Silesian), Language(code=sd, name=Sindhi), Language(code=si, name=Sinhala), Language(code=sk, name=Slovak), Language(code=sl, name=Slovenian), Language(code=so, name=Somali), Language(code=es, name=Spanish), Language(code=su, name=Sundanese), Language(code=sus, name=Susu), Language(code=sw, name=Swahili), Language(code=ss, name=Swati), Language(code=sv, name=Swedish), Language(code=ty, name=Tahitian), Language(code=tg, name=Tajik), Language(code=ber-Latn, name=Tamazight), Language(code=ber, name=Tamazight (Tifinagh)), Language(code=ta, name=Tamil), Language(code=tt, name=Tatar), Language(code=te, name=Telugu), Language(code=tet, name=Tetum), Language(code=th, name=Thai), Language(code=bo, name=Tibetan), Language(code=ti, name=Tigrinya), Language(code=tiv, name=Tiv), Language(code=tpi, name=Tok Pisin), Language(code=to, name=Tongan), Language(code=lua, name=Tshiluba), Language(code=ts, name=Tsonga), Language(code=tn, name=Tswana), Language(code=tcy, name=Tulu), Language(code=tum, name=Tumbuka), Language(code=tr, name=Turkish), Language(code=tk, name=Turkmen), Language(code=tyv, name=Tuvan), Language(code=ak, name=Twi), Language(code=udm, name=Udmurt), Language(code=uk, name=Ukrainian), Language(code=ur, name=Urdu), Language(code=ug, name=Uyghur), Language(code=uz, name=Uzbek), Language(code=ve, name=Venda), Language(code=vec, name=Venetian), Language(code=vi, name=Vietnamese), Language(code=war, name=Waray), Language(code=cy, name=Welsh), Language(code=wo, name=Wolof), Language(code=xh, name=Xhosa), Language(code=sah, name=Yakut), Language(code=yi, name=Yiddish), Language(code=yo, name=Yoruba), Language(code=yua, name=Yucatec Maya), Language(code=zap, name=Zapotec), Language(code=zu, name=Zulu)]
D/ProfileInstaller: Installing profile for com.bnyro.translate
bench: keyboard up for r6 (input type 0x28001, action 6)
bench: keyboard up for r6 (input type 0x28001, action 6)
I/OkHttp: --> POST https://mozhi.aryak.me/api/translate/
I/OkHttp: Content-Type: multipart/form-data; boundary=44bf0084-c3af-42ed-8055-95bc3eed5c39
I/OkHttp: Content-Length: 715
I/OkHttp: 
I/OkHttp: --44bf0084-c3af-42ed-8055-95bc3eed5c39
Content-Disposition: form-data; name="engine"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

google
--44bf0084-c3af-42ed-8055-95bc3eed5c39
Content-Disposition: form-data; name="from"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

auto
--44bf0084-c3af-42ed-8055-95bc3eed5c39
Content-Disposition: form-data; name="to"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

en
--44bf0084-c3af-42ed-8055-95bc3eed5c39
Content-Disposition: form-data; name="text"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

a
--44bf0084-c3af-42ed-8055-95bc3eed5c39--

I/OkHttp: --> END POST (715-byte body)
I/OkHttp: --> POST https://mozhi.aryak.me/api/translate/
I/OkHttp: Content-Type: multipart/form-data; boundary=6d057cf6-8ee0-43ff-be11-a37e3e9d649b
I/OkHttp: Content-Length: 715
I/OkHttp: 
I/OkHttp: --6d057cf6-8ee0-43ff-be11-a37e3e9d649b
Content-Disposition: form-data; name="engine"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

google
--6d057cf6-8ee0-43ff-be11-a37e3e9d649b
Content-Disposition: form-data; name="from"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

auto
--6d057cf6-8ee0-43ff-be11-a37e3e9d649b
Content-Disposition: form-data; name="to"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

en
--6d057cf6-8ee0-43ff-be11-a37e3e9d649b
Content-Disposition: form-data; name="text"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8

a
--6d057cf6-8ee0-43ff-be11-a37e3e9d649b--

I/OkHttp: --> END POST (715-byte body)
I/OkHttp: <-- 500 Internal Server Error https://mozhi.aryak.me/api/translate/ (365ms)
I/OkHttp: Access-Control-Allow-Origin: *
I/OkHttp: Alt-Svc: h3=":443"; ma=2592000
I/OkHttp: Content-Length: 36
I/OkHttp: Content-Security-Policy: default-src 'self'; style-src 'self' 'unsafe-inline'; img-src 'self' data:; font-src 'self'; script-src 'self' 'unsafe-inline'; frame-ancestors 'self'; form-action 'self'; base-uri 'self'; connect-src 'self';
I/OkHttp: Content-Type: text/plain; charset=utf-8
I/OkHttp: Date: Tue, 22 Dec 2026 14:01:22 GMT
I/OkHttp: Referrer-Policy: no-referrer
I/OkHttp: Strict-Transport-Security: max-age=31536000; includeSubDomains; preload
I/OkHttp: Via: 1.1 Caddy
I/OkHttp: X-Content-Type-Options: nosniff
I/OkHttp: X-Frame-Options: SAMEORIGIN
I/OkHttp: X-Xss-Protection: 1; mode=block
I/OkHttp: 
I/OkHttp: request failed with status code: 429
I/OkHttp: <-- END HTTP (366ms, 36-byte body)
E/error: HTTP 500 Internal Server Error
I/OkHttp: <-- 500 Internal Server Error https://mozhi.aryak.me/api/translate/ (839ms)
I/OkHttp: Access-Control-Allow-Origin: *
I/OkHttp: Alt-Svc: h3=":443"; ma=2592000
I/OkHttp: Content-Length: 36
I/OkHttp: Content-Security-Policy: default-src 'self'; style-src 'self' 'unsafe-inline'; img-src 'self' data:; font-src 'self'; script-src 'self' 'unsafe-inline'; frame-ancestors 'self'; form-action 'self'; base-uri 'self'; connect-src 'self';
I/OkHttp: Content-Type: text/plain; charset=utf-8
I/OkHttp: Date: Tue, 22 Dec 2026 14:01:22 GMT
I/OkHttp: Referrer-Policy: no-referrer
I/OkHttp: Strict-Transport-Security: max-age=31536000; includeSubDomains; preload
I/OkHttp: Via: 1.1 Caddy
I/OkHttp: X-Content-Type-Options: nosniff
I/OkHttp: X-Frame-Options: SAMEORIGIN
I/OkHttp: X-Xss-Protection: 1; mode=block
I/OkHttp: 
I/OkHttp: request failed with status code: 429
I/OkHttp: <-- END HTTP (839ms, 36-byte body)
E/error: HTTP 500 Internal Server Error
```
