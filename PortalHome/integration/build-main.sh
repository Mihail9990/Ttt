#!/usr/bin/env bash
# Run only with the trusted Portal Home 1.1 source tree and its local signing key.
set -euo pipefail
root="$(cd "$(dirname "$0")" && pwd)"
src="${1:-/workspace/PortalHome}"
dest="${2:-$PWD/PortalHome-1.2.apk}"
sdk="${ANDROID_HOME:-/workspace/scratch/android}"
export ANDROID_HOME="$sdk"
export GLASS_KEY="${GLASS_KEY:-$sdk/glass-key.p12}"
export GLASS_PASS_FILE="${GLASS_PASS_FILE:-$sdk/signin}"
bt="$sdk/build-tools/35.0.0"
for file in "$src/AndroidManifest.xml" "$src/build.sh" "$src/assets/room.png" "$src/src/app/portal/home/Stands.java" "$GLASS_KEY" "$GLASS_PASS_FILE" "$bt/apksigner" "$bt/aapt2"; do
  [[ -r "$file" ]] || { echo "Missing input: $file" >&2; exit 1; }
done
[[ ! -e "$dest" ]] || { echo "Output already exists: $dest" >&2; exit 1; }
work="$(mktemp -d "${TMPDIR:-/tmp}/portal-main.XXXXXXXX")"
work="$(cd "$work" && pwd)"
export TMPDIR="$work"
node "$root/apply-to-1.1.mjs" "$src" "$work/src"
apk="$work/signed.apk"
OUTPUT="$apk" bash "$work/src/build.sh"
info="$("$bt/aapt2" dump badging "$apk")"
grep -Fq "package: name='app.portal.home' versionCode='3' versionName='1.2'" <<<"$info"
grep -Fq 'android.intent.category.HOME' "$work/src/AndroidManifest.xml"
report="$("$bt/apksigner" verify --verbose --print-certs "$apk")"
expected=3f43fcc2ae58d2ebaae5e95828ac0141f95d3ed7b1f12065162045292d8b8163
actual="$(awk '/^Signer #[0-9]+ certificate SHA-256 digest:/ {print $NF}' <<<"$report")"
[[ "$actual" == "$expected" ]] || { echo 'Signing certificate differs from Portal Home 1.1' >&2; exit 1; }
cp "$apk" "$dest"
sha256sum "$dest"
