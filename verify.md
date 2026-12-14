# Bytecode check

verify: 1 of 36780 app methods have code the JVM cannot map (see verify.md)

- 1 × Expected J, but found .

### androidx/media3/exoplayer/offline/DownloadManager$Task.run()V

Error at instruction 39: Expected J, but found . (instruction 39; declared stack 4, locals 10)

```
  0   L0
  1    ALOAD 0
  2    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.isRemove : Z
  3    IFEQ L1
  4    ALOAD 0
  5    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.downloader : Landroidx/media3/exoplayer/offline/Downloader;
  6    INVOKEINTERFACE androidx/media3/exoplayer/offline/Downloader.remove ()V (itf)
  7   L2
  8    GOTO L3
  9   L1
  10    LDC -1
  11    LSTORE 2
  12    ICONST_0
  13    ISTORE 1
  14   L4
  15    ALOAD 0
  16    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.isCanceled : Z
  17    ISTORE 8
  18   L5
  19    ILOAD 8
  20    IFNE L3
  21   L6
  22    ALOAD 0
  23    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.downloader : Landroidx/media3/exoplayer/offline/Downloader;
  24    ALOAD 0
  25    INVOKEINTERFACE androidx/media3/exoplayer/offline/Downloader.download (Landroidx/media3/exoplayer/offline/Downloader$ProgressListener;)V (itf)
  26   L7
  27    GOTO L3
  28   L8
  29    ASTORE 9
  30   L9
  31    ALOAD 0
  32    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.isCanceled : Z
  33    IFNE L4
  34    ALOAD 0
  35    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.downloadProgress : Landroidx/media3/exoplayer/offline/DownloadProgress;
  36    GETFIELD androidx/media3/exoplayer/offline/DownloadProgress.bytesDownloaded : J
  37    LSTORE 6
  38   L10
>>39    LLOAD 2
  40    LSTORE 4
  41    LLOAD 6
  42    LLOAD 2
  43    LCMP
  44    IFEQ L11
  45    LLOAD 6
  46    LSTORE 4
  47    ICONST_0
  48    ISTORE 1
  49   L11
  50    IINC 1 1
  51   L12
  52    ILOAD 1
  53    ALOAD 0
  54    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.minRetryCount : I
  55    IF_ICMPGT L13
  56    ILOAD 1
  57    INVOKESTATIC androidx/media3/exoplayer/offline/DownloadManager$Task.getRetryDelayMillis (I)I
  58    I2L
  59    INVOKESTATIC java/lang/Thread.sleep (J)V
  60   L14
  61    LLOAD 4
  62    LSTORE 2
  63    GOTO L4
  64   L13
  65    ALOAD 9
  66    ATHROW
  67   L15
  68    ASTORE 9
  69    ALOAD 0
  70    ALOAD 9
  71    PUTFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.finalException : Ljava/lang/Exception;
  72    GOTO L3
  73   L16
  74    ASTORE 9
  75    INVOKESTATIC java/lang/Thread.currentThread ()Ljava/lang/Thread;
  76    INVOKEVIRTUAL java/lang/Thread.interrupt ()V
  77   L3
  78    ALOAD 0
  79    GETFIELD androidx/media3/exoplayer/offline/DownloadManager$Task.internalHandler : Landroidx/media3/exoplayer/offline/DownloadManager$InternalHandler;
```

<!-- class androidx/media3/exoplayer/offline/DownloadManager$Task base64
yv66vgAAADIAgwEANmFuZHJvaWR4L21lZGlhMy9leG9wbGF5ZXIvb2ZmbGluZS9Eb3dubG9hZE1h
bmFnZXIkVGFzawcAAQEAEGphdmEvbGFuZy9UaHJlYWQHAAMBAD1hbmRyb2lkeC9tZWRpYTMvZXhv
cGxheWVyL29mZmxpbmUvRG93bmxvYWRlciRQcm9ncmVzc0xpc3RlbmVyBwAFAQAxYW5kcm9pZHgv
bWVkaWEzL2V4b3BsYXllci9vZmZsaW5lL0Rvd25sb2FkTWFuYWdlcgcABwEABFRhc2sBAA1jb250
ZW50TGVuZ3RoAQABSgEAEGRvd25sb2FkUHJvZ3Jlc3MBADRMYW5kcm9pZHgvbWVkaWEzL2V4b3Bs
YXllci9vZmZsaW5lL0Rvd25sb2FkUHJvZ3Jlc3M7AQAKZG93bmxvYWRlcgEALkxhbmRyb2lkeC9t
ZWRpYTMvZXhvcGxheWVyL29mZmxpbmUvRG93bmxvYWRlcjsBAA5maW5hbEV4Y2VwdGlvbgEAFUxq
YXZhL2xhbmcvRXhjZXB0aW9uOwEAD2ludGVybmFsSGFuZGxlcgEAQ0xhbmRyb2lkeC9tZWRpYTMv
ZXhvcGxheWVyL29mZmxpbmUvRG93bmxvYWRNYW5hZ2VyJEludGVybmFsSGFuZGxlcjsBAAppc0Nh
bmNlbGVkAQABWgEACGlzUmVtb3ZlAQANbWluUmV0cnlDb3VudAEAAUkBAAdyZXF1ZXN0AQAzTGFu
ZHJvaWR4L21lZGlhMy9leG9wbGF5ZXIvb2ZmbGluZS9Eb3dubG9hZFJlcXVlc3Q7AQAGPGluaXQ+
AQDdKExhbmRyb2lkeC9tZWRpYTMvZXhvcGxheWVyL29mZmxpbmUvRG93bmxvYWRSZXF1ZXN0O0xh
bmRyb2lkeC9tZWRpYTMvZXhvcGxheWVyL29mZmxpbmUvRG93bmxvYWRlcjtMYW5kcm9pZHgvbWVk
aWEzL2V4b3BsYXllci9vZmZsaW5lL0Rvd25sb2FkUHJvZ3Jlc3M7WklMYW5kcm9pZHgvbWVkaWEz
L2V4b3BsYXllci9vZmZsaW5lL0Rvd25sb2FkTWFuYWdlciRJbnRlcm5hbEhhbmRsZXI7KVYBAAMo
KVYMABsAHQoABAAeDAAZABoJAAIAIAwADgAPCQACACIMAAwADQkAAgAkDAAWABUJAAIAJgwAFwAY
CQACACgMABIAEwkAAgAqBf//////////DAAKAAsJAAIALgEBEihMYW5kcm9pZHgvbWVkaWEzL2V4
b3BsYXllci9vZmZsaW5lL0Rvd25sb2FkUmVxdWVzdDtMYW5kcm9pZHgvbWVkaWEzL2V4b3BsYXll
ci9vZmZsaW5lL0Rvd25sb2FkZXI7TGFuZHJvaWR4L21lZGlhMy9leG9wbGF5ZXIvb2ZmbGluZS9E
b3dubG9hZFByb2dyZXNzO1pJTGFuZHJvaWR4L21lZGlhMy9leG9wbGF5ZXIvb2ZmbGluZS9Eb3du
bG9hZE1hbmFnZXIkSW50ZXJuYWxIYW5kbGVyO0xhbmRyb2lkeC9tZWRpYTMvZXhvcGxheWVyL29m
ZmxpbmUvRG93bmxvYWRNYW5hZ2VyJDE7KVYMABsAHAoAAgAxAQAKYWNjZXNzJDAwMAEAOyhMYW5k
cm9pZHgvbWVkaWEzL2V4b3BsYXllci9vZmZsaW5lL0Rvd25sb2FkTWFuYWdlciRUYXNrOylaAQAK
YWNjZXNzJDIwMAEAbShMYW5kcm9pZHgvbWVkaWEzL2V4b3BsYXllci9vZmZsaW5lL0Rvd25sb2Fk
TWFuYWdlciRUYXNrOylMYW5kcm9pZHgvbWVkaWEzL2V4b3BsYXllci9vZmZsaW5lL0Rvd25sb2Fk
UmVxdWVzdDsBAAphY2Nlc3MkMzAwDAAUABUJAAIAOAEACmFjY2VzcyQ0MDABAE8oTGFuZHJvaWR4
L21lZGlhMy9leG9wbGF5ZXIvb2ZmbGluZS9Eb3dubG9hZE1hbmFnZXIkVGFzazspTGphdmEvbGFu
Zy9FeGNlcHRpb247DAAQABEJAAIAPAEAE2dldFJldHJ5RGVsYXlNaWxsaXMBAAQoSSlJAQAOamF2
YS9sYW5nL01hdGgHAEABAANtaW4BAAUoSUkpSQwAQgBDCgBBAEQBAAZjYW5jZWwBAAQoWilWAQAs
YW5kcm9pZHgvbWVkaWEzL2V4b3BsYXllci9vZmZsaW5lL0Rvd25sb2FkZXIHAEgMAEYAHQsASQBK
AQAJaW50ZXJydXB0DABMAB0KAAIATQEACm9uUHJvZ3Jlc3MBAAYoSkpGKVYBADJhbmRyb2lkeC9t
ZWRpYTMvZXhvcGxheWVyL29mZmxpbmUvRG93bmxvYWRQcm9ncmVzcwcAUQEAD2J5dGVzRG93bmxv
YWRlZAwAUwALCQBSAFQBABFwZXJjZW50RG93bmxvYWRlZAEAAUYMAFYAVwkAUgBYAQASYW5kcm9p
ZC9vcy9IYW5kbGVyBwBaAQANb2J0YWluTWVzc2FnZQEAKyhJSUlMamF2YS9sYW5nL09iamVjdDsp
TGFuZHJvaWQvb3MvTWVzc2FnZTsMAFwAXQoAWwBeAQASYW5kcm9pZC9vcy9NZXNzYWdlBwBgAQAM
c2VuZFRvVGFyZ2V0DABiAB0KAGEAYwEAA3J1bgEAHmphdmEvbGFuZy9JbnRlcnJ1cHRlZEV4Y2Vw
dGlvbgcAZgEAE2phdmEvbGFuZy9FeGNlcHRpb24HAGgBABNqYXZhL2lvL0lPRXhjZXB0aW9uBwBq
AQAGcmVtb3ZlDABsAB0LAEkAbQEACGRvd25sb2FkAQBCKExhbmRyb2lkeC9tZWRpYTMvZXhvcGxh
eWVyL29mZmxpbmUvRG93bmxvYWRlciRQcm9ncmVzc0xpc3RlbmVyOylWDABvAHALAEkAcQwAPgA/
CgACAHMBAAVzbGVlcAEABChKKVYMAHUAdgoABAB3AQANY3VycmVudFRocmVhZAEAFCgpTGphdmEv
bGFuZy9UaHJlYWQ7DAB5AHoKAAQAewoABABNAQApKElMamF2YS9sYW5nL09iamVjdDspTGFuZHJv
aWQvb3MvTWVzc2FnZTsMAFwAfgoAWwB/AQAEQ29kZQEADElubmVyQ2xhc3NlcwAgAAIABAABAAYA
CQACAAoACwAAABIADAANAAAAEgAOAA8AAAACABAAEQAAAEIAEgATAAAAQgAUABUAAAASABYAFQAA
ABIAFwAYAAAAEgAZABoAAAAKAAIAGwAcAAEAgQAAADkAAwAHAAAALSq3AB8qK7UAISostQAjKi21
ACUqFQS1ACcqFQW1ACkqGQa1ACsqFAAstQAvsQAAAAAQAAAbADAAAQCBAAAAGgAHAAgAAAAOKiss
LRUEFQUZBrcAMrEAAAAAEAgAMwA0AAEAgQAAABEAAQABAAAABSq0ACesAAAAABAIADUANgABAIEA
AAARAAEAAQAAAAUqtAAhsAAAAAAQCAA3ADQAAQCBAAAAEQABAAEAAAAFKrQAOawAAAAAEAgAOgA7
AAEAgQAAABEAAQABAAAABSq0AD2wAAAAAAAKAD4APwABAIEAAAAaAAIAAQAAAA4aBGQRA+hoEROI
uABFrAAAAAAAAQBGAEcAAQCBAAAALwACAAIAAAAjG5kACCoBtQArKrQAOZoAFSoEtQA5KrQAI7kA
SwEAKrYATrEAAAAAAAEATwBQAAEAgQAAAEkABQAHAAAAPSq0ACUhtQBVKrQAJRcFtQBZHyq0AC+U
mQAlKh+1AC8qtAArOgYZBsYAFRkGEAsfECB7iB+IKrYAX7YAZLEAAAAAAAEAZQAdAAEAgQAAAQ0A
BAAKAAAAmSq0ACeZAA8qtAAjuQBuAQCnAHIUACxBAzwqtAA5NggVCJoAYSq0ACMquQByAgCnAFQ6
CSq0ADma/+IqtAAltABVNwYgNwQWBiCUmQAJFgY3BAM8hAEBGyq0ACmjABEbuAB0hbgAeBYEQaf/
sBkJvzoJKhkJtQA9pwALOgm4AHy2AH0qtAArOgkZCcYADhkJEAoqtgCAtgBksQANAAAAEAB6AGcA
AAAQAG8AaQAZAB8AegBnABkAHwBvAGkAJAAuADEAawAkAC4AegBnACQALgBvAGkAMwBDAHoAZwAz
AEMAbwBpAFYAZgB6AGcAVgBmAG8AaQBsAG8AegBnAGwAbwBvAGkAAAABAIIAAAAKAAEAAgAIAAkA
Cg==
-->
