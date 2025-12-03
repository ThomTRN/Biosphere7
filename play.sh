#!/bin/bash

# Lancement du jeu en mode interactif.

JEU=biosphere7
LIB=~/mnt-remise/$JEU/lib
LIBJFX=$LIB/jfx
LOG=./log
JAVA=~/mnt-remise/$JEU/lib/jdk-21.0.5/bin/java

# fonctions
function usage {
  echo "Usage: $0 niveau" >&2
  exit 1
}

# vérification des arguments
if [ "$#" -ne 1 ]; then
    if [ "$#" -ne 2 ]; then
	usage
    else
	if [ "$1" != "-t" ]; then
	    usage
	else
	    CLASSE="jeu.$JEU.player.vue.terminal.Player"
	    NIVEAU=$2
	fi
    fi
else
    if [[ $1 =~ ^[0-9]+$ ]]; then
	CLASSE="jeu.$JEU.player.vue.javafx.Player"
	NIVEAU=$1
    else
	usage
    fi
fi

mkdir -p $LOG

$JAVA --add-opens java.base/java.lang=ALL-UNNAMED -cp "$LIBJFX/*:$LIB/*" $CLASSE $LOG play $NIVEAU 2> $LOG/sortie2.log
