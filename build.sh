#!/usr/bin/env bash
# Usage: ASM_DIR=/path/to/asm-jars ./build.sh narko-visuals-4.7.0.jar
set -euo pipefail
input=$(realpath "$1")
cd "$(dirname "$0")"
: "${ASM_DIR:?set ASM_DIR to the folder with asm-9.x.jar and asm-tree-9.x.jar}"
cp_asm=$(ls "$ASM_DIR"/asm-9*.jar "$ASM_DIR"/asm-tree-9*.jar | paste -sd:)
rm -rf out && mkdir -p out/{stubs,new,tool,jar}
unzip -q "$input" -d out/jar
javac -encoding UTF-8 --release 21 -d out/stubs $(find stub -name '*.java')
javac -encoding UTF-8 --release 21 -cp out/stubs -implicit:none -d out/new src/*.java
javac -encoding UTF-8 -cp "$cp_asm" -d out/tool tools/Patch.java
java -cp "$cp_asm:out/tool" Patch out/jar out/new
cp out/new/com/example/smoke/*.class out/jar/com/example/smoke/
sed -i 's/"version": "4.7.0"/"version": "4.8.1"/' out/jar/fabric.mod.json
(cd out/jar && zip -qr ../narko-visuals-4.8.1.jar .)
echo "Built out/narko-visuals-4.8.1.jar"
