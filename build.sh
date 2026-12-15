#!/bin/bash
# 手工构建「手机价格查询」APK（无 Gradle）。自签名，非商店签名。
set -e
export LC_ALL=C.UTF-8
# 签名密码从环境变量读取，不要把真实密码写进仓库：KS_PASS=你的密码 bash build.sh
KS_PASS="${KS_PASS:-change-me}"
cd "$(dirname "$0")"
export JAVA_HOME="$PWD/toolchain/jdk"
export JAVA_TOOL_OPTIONS="-Xmx384m"
export PATH="$JAVA_HOME/bin:$PATH"
BT="$PWD/toolchain/android-sdk/build-tools/34.0.0"
ANDROID_JAR="$PWD/toolchain/android-sdk/platforms/android-34/android.jar"
OUT="$PWD/build"
mkdir -p "$OUT/classes" "$OUT/dex"

# 1. 把 data.json 快照注入 assets/index.html（占位符 __DATA__）
python3 - <<'PY'
import json
data = open('data.json', encoding='utf-8').read()
html = open('assets/index.html', encoding='utf-8').read()
if '__DATA__' in html:
    html = html.replace('__DATA__', json.dumps(json.loads(data), ensure_ascii=False))
    open('assets/index.html', 'w', encoding='utf-8').write(html)
print('snapshot injected')
PY

# 2. 编译资源并链接
"$BT/aapt2" compile --dir res -o "$OUT/res.zip"
"$BT/aapt2" link -o "$OUT/unsigned.apk" -I "$ANDROID_JAR" \
  --manifest AndroidManifest.xml -A assets "$OUT/res.zip"

# 3. 编译 Java 并转 dex
"$JAVA_HOME/bin/javac" -source 8 -target 8 -bootclasspath "$ANDROID_JAR" \
  -d "$OUT/classes" src/com/maomao/phoneprice/MainActivity.java
"$BT/d8" --lib "$ANDROID_JAR" --min-api 24 --output "$OUT/dex" \
  $(find "$OUT/classes" -name '*.class')

# 4. 把 classes.dex 塞进 APK，对齐，签名
cd "$OUT/dex" && zip -q ../unsigned.apk classes.dex && cd ../..
"$BT/zipalign" -f 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"
if [ ! -f keystore.jks ]; then
  "$JAVA_HOME/bin/keytool" -genkeypair -keystore keystore.jks -alias maomao \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -storepass "$KS_PASS" -keypass "$KS_PASS" \
    -dname "CN=Maomao, O=Maomao, C=CN"
fi
mkdir -p dist
"$BT/apksigner" sign --ks keystore.jks --ks-pass "pass:$KS_PASS" \
  --key-pass "pass:$KS_PASS" \
  --out "dist/手机价格查询.apk" "$OUT/aligned.apk"
python3 - <<'PY'
# 某些 locale 下中文文件名会被写成问号，兜底改回正确名字并清掉 idsig
import glob, os
d = 'dist'
for p in glob.glob(d + '/*'):
    if p.endswith('.idsig'):
        os.remove(p)
    elif p.endswith('.apk') and '?' in os.path.basename(p):
        os.rename(p, os.path.join(d, '手机价格查询.apk'))
PY
echo "APK built: dist/手机价格查询.apk"
