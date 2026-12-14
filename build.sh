set -e
J=/usr/lib/android-sdk/platforms/android-23/android.jar
rm -rf build && mkdir -p build/obj
javac -nowarn --release 8 -cp $J -d build/obj src/MainActivity.java
dalvik-exchange --dex --output=build/classes.dex build/obj
aapt package -f -M AndroidManifest.xml -S res -A assets -I $J -F build/base.apk
(cd build && aapt add base.apk classes.dex)
zipalign -f 4 build/base.apk build/aligned.apk
[ -f key.jks ] || keytool -genkeypair -keystore key.jks -storepass android -keypass android -alias a -keyalg RSA -keysize 2048 -validity 10000 -dname CN=AminoDarling
apksigner sign --ks key.jks --ks-pass pass:android --out ChessVsAnime.apk build/aligned.apk
