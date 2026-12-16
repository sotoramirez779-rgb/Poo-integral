@echo off
chcp 65001 >nul
if not exist out mkdir out
dir /s /b src\*.java test\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
java -Dfile.encoding=UTF-8 -cp out com.andesrent.app.Main
