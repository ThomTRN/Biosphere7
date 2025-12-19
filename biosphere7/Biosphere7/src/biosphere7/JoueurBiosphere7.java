package biosphere7;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

/**
 * Joueur implémentant les actions possibles à partir d'un plateau, pour un
 * niveau donné.
 */
public class JoueurBiosphere7 implements IJoueurBiosphere7 {

    /**
     * Cette méthode renvoie, pour un plateau donné et un joueur donné, toutes
     * les actions possibles pour ce joueur.
     *
     * @param plateau le plateau considéré
     * @param couleurJoueur couleur du joueur
     * @param niveau le niveau de la partie à jouer
     * @return l'ensemble des actions possibles
     */
    @Override
    public String[] actionsPossibles(Case[][] plateau, char couleurJoueur, int niveau) {
        // afficher l'heure de lancement
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS");
        System.out.println("actionsPossibles : lancement le " + format.format(new Date()));
        // se préparer à stocker les actions possibles
        ActionsPossibles actions = new ActionsPossibles();
        // calculer les vitalités sur le plateau initial
        Vitalites vitalites = vitalitesPlateau(plateau);
        // ajout des actions "planter pommier"
        for (int lig = 0; lig < Coordonnees.NB_LIGNES; lig++) {
            for (int col = 0; col < Coordonnees.NB_COLONNES; col++) {
                Coordonnees coord = new Coordonnees(lig, col);
                if (Case.CAR_VIDE == plateau[lig][col].espece) { //Si y a la plante présente
                    ajoutActionPlanter(coord, actions, vitalites, couleurJoueur, plateau);
                } else {
                    ajoutActionCouper(coord, actions, vitalites, lig, col, plateau);
                }
            }
        }
        System.out.println("actionsPossibles : fin");
        return actions.nettoyer();
    }

    /**
     * Somme des vitalités des plantes de chaque joueur sur le plateau.
     *
     * @param plateau le plateau
     * @return la somme des vitalités des plantes de chaque joueur
     */
    static Vitalites vitalitesPlateau(Case[][] plateau) {
        // TODO il y en aura besoin à un moment !
        int SommeRouges = 0;
        int SommeBleus = 0;
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                if (plateau[i][j].espece != Case.CAR_VIDE) { 
                    if (plateau[i][j].couleur == Case.CAR_ROUGE) {
                        SommeRouges += plateau[i][j].vitalite;
                    } else if (plateau[i][j].couleur == Case.CAR_BLEU) {
                        SommeBleus += plateau[i][j].vitalite;
                    }
                }
            }
        }
        return new Vitalites(SommeRouges, SommeBleus);
    }

    /**
     * Ajout d'une action de plantation de pommier dans l'ensemble des actions
     * possibles.
     *
     * @param coord coordonnées de la case où planter le pommier
     * @param actions l'ensemble des actions possibles (en construction)
     * @param vitalites la somme des vitalités sur le plateau avant de jouer
     * l'action
     * @param couleur la couleur du pommier à ajouter
     */
    void ajoutActionPlanter(Coordonnees coord, ActionsPossibles actions,
            Vitalites vitalites, char couleur, Case[][] plateau) {

        Coordonnees[] voisinsDirects = voisines(coord, plateau.length);

        int nbVoisinsOccupes = 0;
        for (Coordonnees i : voisinsDirects) {
            // Sécurité : on compte seulement les VRAIES plantes
            if (plateau[i.ligne][i.colonne].espece != Case.CAR_VIDE) {
                nbVoisinsOccupes++;
            }
        }
        if (nbVoisinsOccupes == 4) {
            return; 
        }
        int bonusVitalite = 0;
        for (Coordonnees j : voisinsDirects) {
            if (plateau[j.ligne][j.colonne].espece != Case.CAR_VIDE) {
                if (plateau[j.ligne][j.colonne].couleur == couleur) {
                    bonusVitalite++;
                }
            }
        }
        int vitalitePlante = 1 + bonusVitalite;

        int perteRouge = 0;
        int perteBleu = 0;

        for (Coordonnees k : voisinsDirects) {
            Case caseVoisine = plateau[k.ligne][k.colonne];

            if (caseVoisine.espece != Case.CAR_VIDE) {
                
                Coordonnees[] voisinsDuVoisin = voisines(k, plateau.length);
                int occupationVoisin = 0;

                for (Coordonnees l : voisinsDuVoisin) {
                    if (plateau[l.ligne][l.colonne].espece != Case.CAR_VIDE) {
                        occupationVoisin++;
                    }
                }

                if (occupationVoisin >= 3) {
                    if (caseVoisine.couleur == Case.CAR_ROUGE) {
                        perteRouge += caseVoisine.vitalite;
                    } else if (caseVoisine.couleur == Case.CAR_BLEU) {
                        perteBleu += caseVoisine.vitalite;
                    }
                }
            }
        }

        int scoreRouge = vitalites.vitalitesRouge - perteRouge;
        int scoreBleu = vitalites.vitalitesBleu - perteBleu;

        if (couleur == Case.CAR_ROUGE) {
            scoreRouge += vitalitePlante;
        } else {
            scoreBleu += vitalitePlante;
        }

        String action = "P" + coord.carLigne() + coord.carColonne() + ","
                + scoreRouge + "," + scoreBleu;
        
        actions.ajouterAction(action);
    }

    /**
     * Fonction qui permet de couper une plante
     * @param coord coordonnées de la case où planter le pommier
     * @param actions l'ensemble des actions possibles (en construction)
     * @param vitalites la somme des vitalités sur le plateau avant de jouer
     * l'action
     * @param lig une ligne
     * @param col une colonne
     * @param plateau le plateau considéré
     */
    void ajoutActionCouper(Coordonnees coord, ActionsPossibles actions, Vitalites vitalites, int lig, int col, Case[][] plateau) {
        int BonusRouge = 0;
        int BonusBleu = 0;
        int TailleLigne = plateau.length;
        int TailleColonne = plateau[0].length;
        Coordonnees[] casesContour = voisines(coord, TailleLigne);
        for (Coordonnees i : casesContour) {
            Case caseActive = plateau[i.ligne][i.colonne];
            if (caseActive.espece != Case.CAR_VIDE && caseActive.vitalite < 9) {
                if (caseActive.couleur == Case.CAR_ROUGE) {
                    BonusRouge++;
                } else if (caseActive.couleur == Case.CAR_BLEU) {
                    BonusBleu++;
                }
            }
        }

        if (Case.CAR_ROUGE == plateau[lig][col].couleur) {
            String action = "C" + coord.carLigne() + coord.carColonne() + ","
                    + (vitalites.vitalitesRouge - plateau[lig][col].vitalite + BonusRouge) + ","
                    + (vitalites.vitalitesBleu + BonusBleu);
            actions.ajouterAction(action);
        } else if (Case.CAR_BLEU == plateau[lig][col].couleur) {
            String action = "C" + coord.carLigne() + coord.carColonne() + ","
                    + (vitalites.vitalitesRouge + BonusRouge) + ","
                    + (vitalites.vitalitesBleu - plateau[lig][col].vitalite + BonusBleu);
            actions.ajouterAction(action);
        }
    }

    /**
     * Renvoie les coordonnées de la case suivante, en suivant une direction
     * donnée.
     *
     * @param c coordonnées de la case d'origine
     * @param d la direction à suivre
     * @return les coordonnées de la case suivante
     */
    static Coordonnees suivante(Coordonnees c, Direction d) {
        return new Coordonnees(c.ligne + Direction.mvtVertic(d),
                c.colonne + Direction.mvtHoriz(d));
    }

    /**
     * Retourne les coordonnées de toutes les cases voisines.
     *
     * @param coord coordonnées de la case considérée
     * @param taille taille du plateau (carré)
     * @return les coordonnées de toutes les cases voisines
     */
    static Coordonnees[] voisines(Coordonnees coord, int taille) {
        Coordonnees[] voisines = new Coordonnees[4];
        int nbVoisines = 0;

        for (int i = 0; i < Direction.cardinales().length; i++) {
            Coordonnees cibles = suivante(coord, Direction.cardinales()[i]);
            if (cibles.ligne >= 0 && cibles.ligne < taille && cibles.colonne >= 0 && cibles.colonne < taille) {
                voisines[nbVoisines] = cibles;
                nbVoisines++;
            }
        }
        return Arrays.copyOf(voisines, nbVoisines);
    }
    
    /**
     * Fonction qui permet d'ajouter l'action fertiliser
     * @param coord coordonnées de la case où planter le pommier
     * @param actions l'ensemble des actions possibles (en construction)
     * @param vitalites la somme des vitalités sur le plateau avant de jouer
     * l'action
     * @param lig une ligne
     * @param col une colonne
     * @param plateau le plateau considéré
     */
    static void ajoutActionFertiliser(Coordonnees coord, ActionsPossibles actions, Vitalites vitalites, int lig, int col, Case[][] plateau) {
        Case planteCible = plateau[lig][col];
        
        // Calcul du bonus selon la catégorie
        int points = 0;
        char cat = planteCible.espece;
        
        if (cat == 'P' || cat == 'S') {
            points = 1;
        } else if (cat == 'B') {
            points = 2;
        } else if (cat == 'D' || cat == 'T' || cat == 'H') {
            points = 3;
        }
    }

}
