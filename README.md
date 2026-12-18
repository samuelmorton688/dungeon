# Donjon

3e projet (sujet au choix).

Lancer : `mvn javafx:run`
Tests : `mvn test`

Flèches = bouger/attaquer, Espace = attendre, R = recommencer, Echap = quitter.

## Classes

package model :
- `Game` : la partie, c'est ce que la vue appelle (`moveHero`, `waitTurn`, `restart`). Fait jouer le héros puis les monstres et regarde si on a gagné/perdu
- `GameState` : en cours / gagné / perdu
- `Dungeon` : la carte avec les cases, les objets et les monstres
- `LevelParser` : lit le texte du niveau
- `Levels` : le niveau du sujet
- `Position`, `Direction` : une case et les 4 directions (dans l'ordre haut, droite, bas, gauche)
- `Tile` (interface) avec `Wall`, `Floor`, `Door`, `Exit`
- `Item` (interface) avec `Key`, `Gold`, `Potion`
- `Hero` : position, vies, clés, or
- `Monster` (abstraite) avec `Goblin` et `Ghost`
- `Look` : enum pour que la vue sache quoi dessiner

package view :
- `DungeonApp` : fenêtre, clavier -> appel au modèle -> redessine. Pas de timer vu que rien bouge tout seul
- `BoardView` : dessine le donjon
- `SidePanel` : le panneau à droite
- `Sprites` : couleurs et lettres

## Choix

Le héros demande jamais à une case ce qu'elle est, il appelle `tile.letHeroIn(hero)` et chaque case répond : le mur dit non, la porte utilise une clé si le héros en a une, etc. Quand il arrive sur une case `heroArrived` est appelé (la sortie fait gagner). Pareil pour les objets avec `pickUp(hero)`.

Les cases et les objets sont des interfaces parce qu'ils ont rien en commun à part les méthodes. Les monstres c'est une classe abstraite parce qu'ils ont tous une position, des PV et le même déroulement de tour, il y a juste `chooseCell()` qui change.

Le seul switch est dans `LevelParser` pour lire les caractères (autorisé par le sujet). Dans la vue j'utilise des EnumMap pour les couleurs.

La porte a un boolean `locked`, une fois ouverte elle le reste.

Les cases possibles sont données au monstre dans l'ordre haut, droite, bas, gauche. Le fantôme prend la plus proche avec un `<` strict donc en cas d'égalité il garde la première.

Quand la partie est finie, `moveHero` et `waitTurn` font plus rien, il y a que `restart()` qui marche.

Les nombres du sujet sont des constantes (`Hero.MAX_LIVES`, `Gold.VALUE`, `Ghost.HEALTH`...).

## Tests

Dans `GameTest` j'ai surtout fait des petits niveaux directement dans les tests, c'est plus simple pour tester un cas précis : murs, porte avec/sans clé, objets, combats, déplacement du fantôme, vies entre 0 et 3, rien ne bouge après la fin, R. Il y a aussi un test sur le vrai niveau avec un petit bot qui va chercher la clé puis la sortie, pour vérifier qu'on peut le finir.
