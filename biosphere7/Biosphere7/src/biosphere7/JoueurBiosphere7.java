package biosphere7;

import java.text.SimpleDateFormat;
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
                    ajoutActionPlanter(coord, actions, vitalites, couleurJoueur);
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
                if (plateau[i][j].couleur == Case.CAR_ROUGE) {
                    SommeRouges = SommeRouges + plateau[i][j].vitalite;
                } else if (plateau[i][j].couleur == Case.CAR_BLEU) {
                    SommeBleus = SommeBleus + plateau[i][j].vitalite;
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
            Vitalites vitalites, char couleur) {
        if (couleur == Case.CAR_ROUGE) {
            String action = "P" + coord.carLigne() + coord.carColonne() + ","
                    + (vitalites.vitalitesRouge + 1) + ","
                    + (vitalites.vitalitesBleu);
            actions.ajouterAction(action);
        } else if (couleur == Case.CAR_BLEU) {
            String action = "P" + coord.carLigne() + coord.carColonne() + ","
                    + (vitalites.vitalitesRouge ) + ","
                    + (vitalites.vitalitesBleu + 1);
            actions.ajouterAction(action);
        }
    }
    
    
    void ajoutActionCouper(Coordonnees coord, ActionsPossibles actions, Vitalites vitalites, int lig, int col, Case[][] plateau) {
        if (Case.CAR_ROUGE == plateau[lig][col].couleur) {
            String action = "C" + coord.carLigne() + coord.carColonne() + ","
                    + (vitalites.vitalitesRouge - plateau[lig][col].vitalite) + ","
                    + (vitalites.vitalitesBleu);
            actions.ajouterAction(action);
        } else if (Case.CAR_BLEU == plateau[lig][col].couleur){
            String action = "C" + coord.carLigne() + coord.carColonne() + ","
                    + (vitalites.vitalitesRouge) + ","
                    + (vitalites.vitalitesBleu - plateau[lig][col].vitalite);
            actions.ajouterAction(action);
        }
    }

}
