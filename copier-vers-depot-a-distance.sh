#!/bin/bash

# Script pour copier votre code source vers votre dépôt, avec les bons droits.

# 2 variables à régler :

# votre identifiant (exemple : ogauwin) :
IDENTIFIANT=votreidentifiant
# chemin vers le répertoire de votre projet NetBeans, sur votre compte (là où se trouvent src/ et test/) :
REP_NETBEANS="/chemin/vers/code"

# ce qui suit n'a pas besoin d'être modifié :

JEU=biosphere7
PROMO=info_s1
REP_SRC="$REP_NETBEANS/src/$JEU"
REP_TEST="$REP_NETBEANS/test/$JEU"
# répertoire de votre dépôt sur Remise
REP_DEPOT="/mnt/netta/users/$IDENTIFIANT/mnt-remise/$JEU/$PROMO/$IDENTIFIANT/depot"
SERVEUR=info-ssh2.iut.u-bordeaux.fr
# copie
scp -P 6666 -r "$REP_SRC"/*.java "$REP_TEST"/*.java $IDENTIFIANT@$SERVEUR:"$REP_DEPOT/$JEU"
# si vous voulez lancer la validation automatiquement :
# ssh -p 6666 $IDENTIFIANT@$SERVEUR "rm -f $REP_DEPOT/sortie.log $REP_DEPOT/compilation.log" 
