#!/usr/bin/env bash
set -euo pipefail

echo "[wiab.pro] macOS (Apple Silicon) dependency installer"

arch_name=$(uname -m)
os_name=$(uname -s)
echo "Detected: ${os_name} ${arch_name}"

if [[ "${os_name}" != "Darwin" ]]; then
  echo "This script is intended for macOS. Aborting." >&2
  exit 1
fi

have() { command -v "$1" >/dev/null 2>&1; }

BREW_BIN="brew"
if ! have "${BREW_BIN}"; then
  cat >&2 <<'EOF'
Homebrew is not installed. Please install it first:

  /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

Then ensure Homebrew is on your PATH (Apple Silicon default):

  echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zprofile
  eval "$(/opt/homebrew/bin/brew shellenv)"

Re-run this script afterwards.
EOF
  exit 2
fi

set -x

# Update formulae (optional but recommended)
${BREW_BIN} update

# Install protoc and Ant
if ! ${BREW_BIN} list --versions protobuf >/dev/null 2>&1; then
  ${BREW_BIN} install protobuf
fi
if ! ${BREW_BIN} list --versions ant >/dev/null 2>&1; then
  ${BREW_BIN} install ant
fi

set +x

echo
echo "Installed versions:"
if have protoc; then
  echo -n "  protoc: " && protoc --version
else
  echo "  protoc: NOT FOUND on PATH"
fi
if have ant; then
  echo -n "  ant:    " && ant -version
else
  echo "  ant:    NOT FOUND on PATH"
fi

echo
echo "Fetching a matching protobuf-java runtime jar (4.29.3) into third_party..."

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
DEST_DIR="${ROOT_DIR}/third_party/runtime/protobuf"
mkdir -p "${DEST_DIR}"
JAR_VER="4.29.3"
JAR_NAME="protobuf-java-${JAR_VER}.jar"
JAR_URL="https://repo1.maven.org/maven2/com/google/protobuf/protobuf-java/${JAR_VER}/${JAR_NAME}"

if [[ ! -f "${DEST_DIR}/${JAR_NAME}" ]]; then
  echo "Downloading ${JAR_NAME} ..."
  if have curl; then
    curl -fL "${JAR_URL}" -o "${DEST_DIR}/${JAR_NAME}"
  elif have wget; then
    wget -O "${DEST_DIR}/${JAR_NAME}" "${JAR_URL}"
  else
    echo "Neither curl nor wget found; cannot download ${JAR_NAME}." >&2
  fi
else
  echo "Already present: ${DEST_DIR}/${JAR_NAME}"
fi

echo
echo "If 'protoc' or 'ant' were not found, ensure Homebrew's bin is on PATH."
echo "Apple Silicon default: export PATH=/opt/homebrew/bin:\$PATH"
echo
echo "Done. You can now run: sbt compile"
