#!/usr/bin/env bash
# Monta o APK do Breve no Ubuntu 24.04, sem Android Studio.
# Ferramentas: sudo apt install default-jdk-headless aapt apksigner zipalign dalvik-exchange libandroid-23-java
set -euo pipefail
cd "$(dirname "$0")"
JAR="${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}"
CHAVE="${CHAVE:-breve.keystore}"
export SENHA="${SENHA:-breve-notas}"

rm -rf saida && mkdir -p saida/{gen,classes,assets/www}
cp -r ../index.html ../transcrever.js ../exemplo.mp3 ../manifest.webmanifest ../fontes ../icones saida/assets/www/

aapt package -f -m -J saida/gen -M AndroidManifest.xml -S res -A saida/assets -I "$JAR" -F saida/base.apk
javac -nowarn -Xlint:-options -encoding UTF-8 -source 8 -target 8 -bootclasspath "$JAR" -d saida/classes \
  $(find src saida/gen -name '*.java')
dalvik-exchange --dex --min-sdk-version=24 --output=saida/classes.dex saida/classes
(cd saida && aapt add base.apk classes.dex >/dev/null)
zipalign -f -p 4 saida/base.apk saida/alinhado.apk

# A chave assina o app. Atualizações só instalam por cima se usarem a mesma chave: guarde o arquivo e não publique.
if [ ! -f "$CHAVE" ]; then
  keytool -genkeypair -keystore "$CHAVE" -storetype PKCS12 -storepass:env SENHA -alias breve \
    -keyalg RSA -keysize 2048 -validity 10950 -dname "CN=Breve"
fi
apksigner sign --ks "$CHAVE" --ks-key-alias breve --ks-pass env:SENHA --out saida/Breve.apk saida/alinhado.apk
apksigner verify --verbose saida/Breve.apk | head -5
(cd saida && sha256sum Breve.apk | tee Breve.apk.sha256)
echo "Pronto: android/saida/Breve.apk"
