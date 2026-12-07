#!/bin/sh
# Compila o projeto (JDK 17+)
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java') && echo "Compilado com sucesso."
