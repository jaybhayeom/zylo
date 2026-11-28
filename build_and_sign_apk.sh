#!/bin/bash

set -e

BUILD_TYPE="release"
MODULE="androidApp"
KEYSTORE_PATH="./zylo-release.jks"
KEYSTORE_PASSWORD="${KEYSTORE_PASSWORD}"
KEY_ALIAS="${KEY_ALIAS}"
KEY_PASSWORD="${KEY_PASSWORD}"

if [ -z "$KEY_PASSWORD" ] || [ -z "$KEYSTORE_PASSWORD" ] || [ -z "$KEY_ALIAS" ]; then
  echo "Error: KEYSTORE_PASSWORD, KEY_ALIAS, and KEY_PASSWORD environment variables must be set"
  exit 1
fi

while [[ "$#" -gt 0 ]]; do
  case $1 in
    --release) BUILD_TYPE="release" ;;
    --debug) BUILD_TYPE="debug" ;;
    --vivo) MODULE="vivoAndroidApp" ;;
    *) echo "Unknown parameter: $1"; exit 1 ;;
  esac
  shift
done

APK_OUTPUT_DIR="./$MODULE/build/outputs/apk/$BUILD_TYPE"
BUILD_TOOLS_PATH="$ANDROID_HOME/build-tools/$(ls "$ANDROID_HOME/build-tools" | sort | tail -n 1)"
APKSIGNER="$BUILD_TOOLS_PATH/apksigner"
ZIPALIGN="$BUILD_TOOLS_PATH/zipalign"

./gradlew ":$MODULE:assemble${BUILD_TYPE^}"

APK_PATH="$APK_OUTPUT_DIR/Zylo.apk"
if [ ! -f "$APK_PATH" ]; then
  echo "Error: $APK_PATH not found"
  exit 1
fi

ALIGNED_APK_PATH="$APK_OUTPUT_DIR/Zylo-aligned.apk"
"$ZIPALIGN" -v -f 4 "$APK_PATH" "$ALIGNED_APK_PATH"
"$APKSIGNER" sign \
  --alignment-preserved \
  --ks "$KEYSTORE_PATH" \
  --ks-key-alias "$KEY_ALIAS" \
  --ks-pass pass:"$KEYSTORE_PASSWORD" \
  --key-pass pass:"$KEY_PASSWORD" \
  --out "$APK_PATH" \
  "$ALIGNED_APK_PATH"
rm -f "$ALIGNED_APK_PATH" "$APK_OUTPUT_DIR"/*.idsig
"$APKSIGNER" verify --verbose "$APK_PATH"
