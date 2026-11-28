# Biosphere7 — jeu de plateau et intelligences artificielles en Java

Implémentation des règles du **jeu de plateau Biosphere7** puis conception d'**intelligences artificielles** capables de jouer contre d'autres IA via un serveur de jeu.

Projet réalisé dans le cadre de la **SAÉ S1.02 — Comparaison d'approches algorithmiques** du BUT Informatique (IUT de Bordeaux, 2025-2026).

---

## Le jeu

- Plateau de **14 × 14 cases** (lignes `a` à `n`, colonnes `A` à `N`).
- Deux joueurs, **rouge** et **bleu**, jouent chacun à leur tour, pendant 40 tours au plus.
- Chaque joueur plante des végétaux (pommiers…) dotés d'une **vitalité** de 1 à 9.
- Les règles se débloquent niveau par niveau : planter, couper, symbiose entre plantes, étouffement, fertilisation…
- Le gagnant est celui dont les plantes ont la plus grande vitalité totale.

## Déroulement du projet

### Phase 1 — Les règles (individuel)

Codage de la méthode qui calcule **toutes les actions possibles** d'un joueur, pour chaque niveau. Chaque niveau validé par le serveur de l'IUT révèle les règles du suivant.

### Phase 2 — Les IA (en binôme)

Chaque membre du binôme a conçu ses propres IA, qui s'appuient sur le moteur de règles de la phase 1 pour ne jamais proposer d'action interdite (sous peine de disqualification). Les IA communiquent avec un serveur de jeu (« Grand Ordonnateur ») par **TCP**.

| IA | Stratégie |
|---|---|
| **IA gloutonne** | Choisit l'action qui maximise immédiatement l'écart de vitalité avec l'adversaire. Efficace contre une IA aléatoire. |
| **IA à long terme** | Donne un bonus aux actions qui regroupent ses plantes et un malus aux cases entourées d'ennemis, puis choisit le meilleur total. |
| **IA de mon binôme** (retenue) | Évaluation complète du plateau, vérification du format de chaque action avant envoi, abandon propre en dernier recours. |

Les IA ont été comparées en tournoi contre plusieurs IA de référence de difficulté croissante.

## Technologies

- **Java**
- **JUnit** (tests unitaires)
- **NetBeans** / **Ant**
- **Git** / GitLab (commits et tags pour suivre les niveaux)

## Structure du dépôt

```
.
├── src/biosphere7/
│   ├── JoueurBiosphere7.java     # moteur de règles : actions possibles
│   ├── IABiosphere7.java         # intelligence artificielle
│   ├── TcpGrandOrdonnateur.java  # communication avec le serveur de jeu
│   ├── Coordonnees.java, Direction.java, Vitalites.java, Case.java, Utils.java
│   └── MonTacheron.java          # IA aléatoire de référence
├── test/biosphere7/              # tests JUnit
└── build.xml
```

## Lancer les tests

```bash
ant test
```

> ⚠️ Le serveur de jeu et l'interface graphique ne sont accessibles que depuis le réseau de l'IUT.

---

## Équipe

| Membre | Contribution |
|---|---|
| Thomas Tran | Moteur de règles (phase 1), deux IA (gloutonne et à long terme) |
| Allam F. | IA retenue pour les parties en binôme |

## Contexte

Projet pédagogique de l'IUT de Bordeaux. Le squelette (classes utilitaires, serveur de jeu) est fourni par l'équipe enseignante.
