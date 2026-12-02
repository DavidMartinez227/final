@echo off
if not exist out mkdir out
javac -encoding UTF-8 -d out src\Main.java src\modelo\*.java src\vista\*.java src\controlador\*.java
java -cp out Main predios.csv
pause
