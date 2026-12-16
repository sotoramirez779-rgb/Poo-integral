#!/bin/bash
# Compila y ejecuta AndesRent (Linux / macOS)
mkdir -p out
javac -encoding UTF-8 -d out $(find src test -name "*.java") && java -Dfile.encoding=UTF-8 -cp out com.andesrent.app.Main
