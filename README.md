# Levi Launcher 32-bit — starter project

Project Android Studio (Kotlin) untuk antarmuka launcher tanpa tombol Google Sign-In.

## Build
1. Buka folder `LeviLauncher32` di Android Studio.
2. Gunakan JDK 17 dan Android SDK 35.
3. Tunggu Gradle Sync.
4. Pilih **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. APK debug biasanya berada di `app/build/outputs/apk/debug/app-debug.apk`.

## Catatan penting
- Konfigurasi native ABI dibatasi ke `armeabi-v7a`.
- Ini adalah kerangka antarmuka launcher, bukan launcher Minecraft Java lengkap.
- Runtime Java/renderer dan integrasi peluncuran Minecraft belum disertakan. Untuk menjalankan Minecraft di Android, integrasikan runtime yang kompatibel dan ikuti lisensi serta proses autentikasi resmi.
- Nickname lokal tidak menggantikan kepemilikan atau autentikasi akun Minecraft.
