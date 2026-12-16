# mytop-android

Android code that OniiDroid and Enginehost share. For now that is the download engine (below), moved here from
`bi0shacker001/aria2-engine` with its history; the platform-neutral parts of it live in `mytop-downloads`, which
this repo takes by source as a submodule (`vendor/mytop-downloads`) and compiles in. No AARs are published: a program
pins this repo's tag and builds it from source.

## The download engine

aria2 (libaria2) as an isolated Android download engine, shared by droidtop and Enginehost: an NDK build of
libaria2, an isolated engine service under the sandbox library's lockdown, a JNI layer and a small Kotlin API.
See [docs/design.md](docs/design.md).

Build one ABI (needs the NDK in `ANDROID_NDK_HOME`):

    build/build.sh arm64-v8a out/arm64-v8a
    build/smoke.sh arm64-v8a out/arm64-v8a

## Licence

GPL-3.0-or-later (see LICENSE). aria2, as aniki-dl (`vendor/aniki-dl`, our modified fork: github.com/mytop-project/aniki-dl), is GPL-2.0-or-later with an exception
for linking OpenSSL; OpenSSL is Apache-2.0; expat is MIT.
