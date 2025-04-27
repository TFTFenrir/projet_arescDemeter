# l2s4-projet-2025

Vous devez *forker* ce projet dans votre espace de travail Gitlab (bouton `Fork`) et vidéo sur le [portail](https://www.fil.univ-lille.fr/portail/index.php?dipl=L&sem=S4&ue=Projet&label=Documents)
Un unique fork doit être réalisé par équipe.

Une fois cela réalisé, supprimer ces premières lignes et remplissez les noms des membres de votre équipe.
N'oubliez pas d'ajouter les autres membres de votre équipe aux membres du projet, ainsi que votre enseignant·e (statut Maintainer).

# Equipe

- hugo BAILLIEUX
- ismael KOUBAA
- louis CHMIELEWSKI
- erwann ALLENDER

# Sujet

[Le sujet 2025](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2025.pdf)

# Livrables

Les paragraphes concernant les livrables doivent être rempli avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

### Atteinte des objectifs

Nous avons effectué les classes Resource et ces sous-classes, Tile et ces sous-classe et Board. De plus, nous avons avancé sur les classes de Player, Building et aussi Position utile pour Board.
Mais aussi, les tests de l'intégralité des classes décrites ci-dessus sont écrits.
A présent, je vais vous expliquer les choix que nous avons fait pour les diffférentes classes :

![alt text](UML/UML_Livrable_1.png)

1. Resource :

Concernant la classe Resource, nous avons choisi de la définir sous forme d'un nom car pour l'instant la seule chose qui défini une ressource est son nom et rien d'autres.
Concernant les méthodes, nous avons défini les méthodes basiques tels que :
    - Constructeur Resource,
    - getName() : pour récupérer son nom,
    - equals() : pour vérifier si une ressource est égale à une autre,
    - toString() : pour avoir une description sous forme d'un String d'une ressource.
Puis, pour garantir le principe OCP, nous avons utilisé l'héritage afin de pouvoir ajouter des ressources sans modifier le code existant, mais aussi pour profiter du code existant dans la classe Resource sans le reécrire. Puis, pour les classes héritantes de Resource (Ore, Warrior, Wheat, Wood etc..), nous avons imposé le nom de la Resource car nous le connaissons d'avance.

Ensuite, sachant qu'un plateau est composé de tuiles, nous avons décidé de coder Tile.

2. Tile :

Concernant Tile, nous avons défini cette classe par un nom, une ressource, un propriétaire et un bâtiment. Nous avons fait ces choix car :
    - nom : car cela est basique et utile notamment pour factoriser du code pour DisplayTile(),
    - ressource : car un Tile d'un type apporte une certaine Resource en fonction du type de Tile,
    - building : car on sait que dans les jeux on pourra construire un batiment sur un Tile, cependant à la construction de Tile, Building est égale à null car elle ne comporte aucun bâtiment,
    - owner : car un joueur peut être propriétaire d'une tuile pour y construire un building par exemple.

Puis, voici les explications pour le choix des méthodes de Tile :
    - Constructeur Tile : name et resource défini comme on le veut, et le propriétaire et le batiment sont initialisé à null car aucun sont présent de base sur la tuile,
    - getName(), getResource(), getOwner(), getBuilding() : les accesseurs pour accéder aux attributs
    - setOwner() : pour initialiser un propriétaire une Tile,
    - putBuilding() : même principe pour un bâtiment,
    - displayTile() : permet d'afficher une tuile

De plus, comme pour Resource, nous avons utilisé l'héritage afin de garantir le principe OCP, et pour pouvoir ajouter sans problème un nouveau type de Tile. Cependant, pour des questions de factoristation de code pour des méthodes dans le futur, nous avons pris la décision de créer deux classes intermédiaires qui hérite de Tile : Terrestrial et Aquatique. De plus, nous avons fait ce choix car les tuiles de type Terrestrial ont des propriétés en commun que les tuiles de Type Aquatique n'ont pas.
Puis, pour les classes qui hérite de Terrestrial, il y a : 
    - Field : qui est défini avec sa ressource associé (Wheat),
    - Forest : qui est défini avec sa ressource associé (Wood),
    - Mountain : qui est défini avec sa ressource associé (Ore),
    - Pasture : qui est défini avec sa ressource associé (Sheep),
Et, pour l'instant, la seule classe qui hérite de Aquatique est :
    - Sea : qui est défini avec aucune ressource car elle n'en a pas.

Puis, nous avons créer la classe Position car elle est utile pour définir des cases dans Board.

3. Position 

Concernant Position, elle est défini par un X (abscisse) et un Y (ordonné) tous les deux de type int.
Les méthodes dans cette classe sont :
    - constructeur Position,
    - getX(), getY() : les accesseurs
    - equals() : pour comparer une position avec une autre.

Puis, pour terminer ce livrable, nous avons fait la classe Board.

4. Board

Concernant Board, elle est défini par :
    - size : de type int permettant aux joueurs de définir la taille du plateau qu'il veut
    - board : c'est un tableau de tableau de Tile car dans l'énoncé elle l'est décrite comme cela.
Pour les méthodes :
    - Constructeur Board : size sera donné par l'utilisateur et le board sera un tableau de tableau de Tile de taille donné par l'utilisateur
    - numbersOfTilesSea() : permet de calculer le nombre de Tile de type Mer qui devront être présent dans le Board (2/3 doivent être de type mer),
    - numbersOfTileNotSea() : permet de calculer le reste de Tile qui ne devront pas être de type mer (1/3 sont par conséquent pas de type Mer),
    - putTile() : permet de positionner une Tile dans la Board,
    - getTile() : récupère la Tile à une certaine position, cela sera utile pour savoir si la board sera valide,
    getSize() : accesseur,
    - displayBoard() : permet d'afficher le tableau,
    - IsValidPositionOfTile() : permet de savoir si une Tile est bien positionner,
    - choiceTerrestrialTile() : permet de choisir aléatoirement une Tile de type terreste a créer pour générer le board dans generateBord() mais celle-ci doit être re-étudiée car elle ne respecte pas le principe OCP,
    - generateListOfTile() : permet de créer une liste de Tile de tous les types en respectant les quotas imposés (2/3 type mer), nous avons choisi cela pour simplifier la méthode generateBoard(),s,
    - fillBoard() : permet de remplir la board de Tile generé aléatoirement
    - generateBoard() : génére la board en utilisant les méthodes crée avant.

Pour exécuter cela, nous avons écrit le main :

5. Main

Lors de son exécution, un message apparaît demandant si la taille du tableau l'utilisateur, si l'entrée est valide, elle affiche le board de la taille correspondante, sinon elle capture l'exception et affiche un messsage d'erreur. 

En plus, nous avons commencé à coder les classes Player, Building

6. Player

Concernant les attributs de player, il est défini par un nom et à la création, un HashMap est crée, celui-ci permet de pouvoir mettre la Resource ainsi que le nombre de ressource de ce type qu'il contient.
Puis, pour les méthodes, il y a :
    - Constructeur Player,
    - getName(), getAllRessources() : accesseurs,
    - countOfResource() : donne le nombre de ressources d'un joueur,
    - toString() : donner une présentation sous forme d'un String d'un joueur.

7. Building

Concernant Building, une variable MULTIPLICATOR est défini en tant que variable static car elle permettra de modifier le multiplicateur appliqué aux constructions. Exemple, si un jour, on veut qu'un bâtiment multiplie par 5 le nombre de ressource obtenu par celle-ci on le pourra. Puis, pour l'instant, nous avons juste défini un building par un nom mais cela n'est pas définitif.
Concernant les méthodes, seul l'accesseur getName() est défini.

8. Commandes
# Pour exécuter l'ensemble de ces lignes de commande, il faut être dans le dossier du projet.

# Génération de la documentation 

```javadoc -sourcepath src -subpackages game_util -d docs```

# Compilation 

```javac -sourcepath src src/game_util/*.java -d classes```
```javac -sourcepath src src/game/*.java -d classes```

# Compilation des tests

```javac -classpath junit-console.jar:classes test/game/*.java test/game_util/*.java test/game_util/tile/*.java test/game_util/tile/aquatique/*.java test/game_util/tile/terrestre/*.java test/game_util/resource/*.java test/game_util/actions/*.java -d classes```

## Exécution des tests

```java -jar junit-console.jar -classpath test:classes -scan-classpath```

# Exécution du programme

```java -classpath classes game_util.Main```

# Création d'un jar exécutable

```jar cvfe Livrable_1.jar game_util.Main -C classes .```

# Exécution du fichier jar

```java -jar Livrable_1.jar```

### Difficultés restant à résoudre

A ce stade, les seules "difficultés" à résoudre sont : 
    - le problème dans la méthode choiceTerrestrialTile() pour qu'il respecte le principe OCP,
    - "à vérifier mais il me semble que parfois une tuile est placé dans un endroit alors qu'elle ne peux pas l'être.",
    - l'ensemble des fichiers de tests ne s'affiche pas lors de l'exécution de la commande. 

## Livrable 2

### Atteinte des objectifs

![alt text](UML/UML_Livrable_2.png)

Concernant la classe Building, nous avons défini une structure de base pour représenter les différents types de bâtiments que les joueurs peuvent construire sur le plateau. Voici un résumé des principales caractéristiques et méthodes de cette classe et de ses sous-classes :

Attributs de la classe Building

    size : La taille du bâtiment.
    multiplicatorResource : Un multiplicateur appliqué aux ressources obtenues par le bâtiment.
    name : Le nom du bâtiment.

Méthodes de la classe Building

    Building(int size, int multiplicatorResource, String name) : Constructeur de la classe Building.
    getName() : Retourne le nom du bâtiment.
    getSize() : Retourne la taille du bâtiment.
    getMultiplicatorResource() : Retourne le multiplicateur de ressources du bâtiment.
    canBuildAt(Board board, Position pos) : Méthode abstraite pour vérifier si le bâtiment peut être construit à la position donnée sur le plateau.

Sous-classes de Building

Nous avons créé plusieurs sous-classes de Building pour représenter différents types de bâtiments, chacun avec ses propres caractéristiques et méthodes spécifiques.

Farm

La classe Farm représente une ferme que les joueurs peuvent construire pour produire des ressources. Voici les principales méthodes de cette classe :

    Farm() : Constructeur de la classe Farm.
    evolveToExploitation() : Fait évoluer la ferme en exploitation, augmentant sa taille et son multiplicateur de ressources.
    canBuild(Player player) : Vérifie si le joueur a suffisamment de ressources pour construire une ferme.
    canBuildAt(Board board, Position pos) : Vérifie si une ferme peut être construite à la position donnée sur le plateau.

Army

La classe Army représente une armée que les joueurs peuvent construire pour défendre leurs territoires ou attaquer d'autres joueurs. Voici les principales méthodes de cette classe :

    Army() : Constructeur de la classe Army.
    getNbWarrior() : Retourne le nombre de guerriers dans l'armée.
    addWarrior() : Ajoute un guerrier à l'armée.
    verifyNbWarrior() : Vérifie si l'armée a le nombre requis de guerriers.
    evoluteToCamp() : Fait évoluer l'armée en camp, augmentant son multiplicateur de ressources.
    canBuild(Player player) : Vérifie si le joueur a suffisamment de ressources pour construire une armée.
    canBuildAt(Board board, Position pos) : Vérifie si une armée peut être construite à la position donnée sur le plateau.

### Difficultés restant à résoudre

Gestion des ressources : Assurer que les joueurs ont les ressources nécessaires pour construire les bâtiments.
Positionnement des bâtiments : Vérifier que les bâtiments peuvent être construits aux positions spécifiées sur le plateau.
Évolution des bâtiments : Implémenter la logique pour faire évoluer les bâtiments (par exemple, faire évoluer une ferme en exploitation ou une armée en camp).

Cependant, pour la finaliser ce livrable correctement, il reste à :
    Finaliser l'UML : Factoriser correctement les codes qui peuvent l'être, organiser correctement les méthodes pour pas que de classes soit trop encombrées.
    Finaliser les tests : Écrire des tests complets pour vérifier le bon fonctionnement des méthodes de construction et d'évolution des bâtiments.
    Optimiser le code : Améliorer l'efficacité des méthodes de vérification et de construction des bâtiments.
    Intégration avec le reste du projet : Assurer que les classes Building et leurs sous-classes s'intègrent bien avec les autres parties du projet, notamment les classes Player et Board.
    Finaliser le Main : Écrire les différentes lignes de code permettant de respecter l'énoncé de ce livrable.

## Livrable 3

![Livrable 3](UML/UML_Livrable_3.png)

![Livrable Projet final](UML/UML_Projet.png)

### Atteinte des objectifs

Pour ce livrable, nous avons décidé de se placer dans un dossier nommé game, pour représenter les jeux, admettons que l'on veut créer un nouveau jeu avec ses propres règles, de manière à bien respecter le principe OCP. Ce package, définissant les jeux, va piocher ce dont il a besoin dans game_util (pour les utilities) pour définir sont fonctionnement. Les jeux Ares et Demeter ont des choses en commun, ce qui nous a conforté dans l'idée de choisir les classes Ares et Demeter, héritant de Game, pour représenter les jeux que nous avons à modéliser. Voici comment sont organisés ses classes :


1. Organisation pour les jeux

--> Game (abstract)

Attributs : - Board board => la board de la game
            - int nbPlayers => le nombre de joueurs, qui servira pour des boucles, par exemple pour faire jouer les joueurs un par un
            - List<Player> players => la liste des joueurs

Méthodes :  - Board getBoard() => un accesseur pour la board
            - int getNbPlayers() => un accesseur pour le nombre de players
            - displayBoard() => affiche la board
            - namePlayers(int nbPlayers) => permet de nommer les joueurs un par un
            - buildPort(Player player) => permet de construire un port
            - startGame() => méthode a appeler lorsqu'on commence une partie
            - abstract playATurn() => permet un tour lors d'une partie quand le joueur doit jouer son tour
            - abstract calculateScore(Player player) => calcule le score du joueur
            - abstract Player isWinner() => permet de savoir si un player a gagner


--> Ares (hérite de Game)

Attributs : - Board board => la board de la game
            - int nbPlayers => le nombre de player de la game
            - Player[] players => les players de la game
            - String objective => l'objectif à atteindre pour gagner la partie

Méthodes :  - playATurn(Player player, int n) => permet un tour lors d'une partie quand le joueur doit jouer son tour
            - String chooseObjective() => renvoie l'objectif choisi aléatoirement pour la partie 
            - calculateScore(Player player) => calcule le score du player
            - isWinner() => vérifie si un player a gagné la partie en focntion de l'objectif


--> Demeter (hérite de game)

Attributs : - int nbThiefs => le nombre de voleurs

Méthodes :  - buildFarm(Player player, Position pos) => construit une ferme
            - canBuyThief(Player player) => vérifie si le player peut acheter un joueur
            - buyThief(Player player) => le player achète un voleur
            - useThief(Player player) => le player utilise le voleur
            - playATurn(Player player, int n) => permet un tour lors d'une partie quand le joueur doit jouer son tour
            - Player isWinner() => vérifie si un player a gagné la partie en focntion de l'objectif
            - calculateScore(Player player) => calcule le score du player
            - checkWinner() => vérifie si un joueur est un winner
            - announceWinner(Player winner) => annonce le joueur gagnant
            - startGame() => méthode a appeler lorsqu'on commence une partie


Comme on peut le voir si on regarde l'intérieur des classes, certaines méthodes ne sont pas finis. En effet, nous nous sommes rendu compte que nous allions trop loin par rapport à ce qui est demandé dans le rendu du livrable 3. Nous avons mit ce que nous faisions de côté pour nous concentrer pleinement sur le livrable 3. De nombreuses modifications ont été apportés dans les classes des précédents livrables. 


2. Modification apportés sur les classes des Building

Le plus gros travaille a été toutes les méthodes consistant à vérifier si le joueur peut faire l'action qu'il souhaite. C'est à dire vérifier toutes les conditions pour qu'il puisse construire le batiment ou faire l'action qu'il souhaite.
**Actuellement ces méthodes sont placés dans les fichiers qui leurs sont liés (exemple: canBuild Port dans la classe Port), nous allons implémenter une interface pour le livrable 4 pour les actions, de manière à mieux respecter le principe OCP et améliorer la factorisation du code**
Pour voir le placement des méthodes merci de voir l'UML ci joint (cf Livrable 3)


3. Commandes

# Pour exécuter l'ensemble de ces lignes de commande, il faut être dans le dossier du projet (l-2-s-4-projet-2025/src/)

# Génération de la documentation 

```javadoc -sourcepath src -subpackages game_util game -d docs```

# Compilation 

```javac -sourcepath src src/game_util/*.java -d classes```
```javac -sourcepath src src/game/*.java -d classes```
(comme précisé plus haut, nous avons commencé le livrable 4, c'est à dire le projet finalisé, il est normal que tout les fichiers ne compilent pas)

# Compilation des fichiers main pour les livrable Livrable3ares et Livrable3demeter

```javac -sourcepath src src/game_util/Livrabledemeter.java -d classes```
```javac -sourcepath src src/game_util/Livrableares.java -d classes```

# Compilation des tests

```javac -classpath junit-console.jar:classes test/game_util/*.java test/game_util/tile/*.java test/game_util/tile/aquatique/*.java test/game_util/tile/terrestre/*.java test/game_util/resource/*.java -d classes```
(nous vous invitons à utiliser les tests dans l'interface de VSCode, des erreurs peuvent être générés dans le terminal)

## Exécution des tests

```java -jar junit-console.jar -classpath test:classes -scan-classpath```

# Exécution des programmes

```java -classpath classes game_util.Livrable3ares```
```java -classpath classes game_util.Livrable3demeter```

# Création des jar exécutables

```jar cvfe Livrable3ares.jar game_util.Livrableares -C classes .```
```jar cvfe Livrable3demeter.jar game_util.Livrabledemeter -C classes .```

# Exécution des fichier jar

```java -jar Livrable3ares.jar```
```java -jar Livrable3demeter.jar```


4. Petits defaults ne respectant pas ce qui est demandé pour le livrable

 - On souhaite que tout soit automatique lors de l'éxécution des jar, or on doit quand même entrer la taille de la Board. Elle est souhaité de taille 10 dans le livrable, il faut donc entrez 10
 - Les tests des classes Game, Ares et Demeter ne sont pas tous rédigés, comme les méthodes qui font parties de cette classe. Ce sont des classes pour le livrable 4.
 - Les traces obtenues dans le terminal sont propres à notre projet, nous n'avons pas voulu faire exactement comme dans le mail car on spécifie que ce sont des traces possibles

### Difficultés restant à résoudre

Il nous reste à replacer toutes les méthodes pour mettre en forme l'interface des actions, des améliorations sont a apportés pour optimiser notre projet de manière à avoir le moins de code possible. Nous voyons que quelques méthodes restantes sont encore à rédiger pour finir notre projet, mais globalement le plus gros a été fait.

## Livrable 4

![Building (Projet final)](UML/Building.png)
![Game (Projet final)](UML/Game.png)
![Player-Board (Projet final)](UML/Player-Board.png)
![Resource (Projet final)](UML/Resource.png)
![Tile-Position (Projet final)](UML/Tile-Position.png)
![Actions (Projet final)](UML/Actions.png)

### Atteinte des objectifs

A ce stade, nous avons terminé le jeu Arès et Demeter pour la manière interactive. 

Concernant les choix de programmation, comme précisé dans le livrable 3, nous avons décidez de changer la représentation de nos actions en privilégiant une interface. Cela permet ainsi de respecter la norme OCP. De plus, cela factorise le code du projet lors de l'utilisation de ces dernières.

Ensuite, nous avons également rédiger les tests qui leurs sont associées tout en respectant la consigne donnée, c'est-à-dire utiliser les tests Input lorsque c'est possible.

En ce qui concerne la modélisation de Ares et Demeter en tant que tel, nous avons choisi de rédiger une classe Game pour placer les choses qu'une game de Ares et qu'une game de Demeter ont en commun. Les classes Ares et Demeter héritent donc de cette dernière. On aurait pu placer la liste d'actions avec les actions que les jeux partagent dans Game, mais nous avons préféré initialiser la totalité des actions dans chaque jeu respectif pour adapter au mieux les extensions éventuelles à notre code, autrement dit le respect du principe OCP.

A propos des différents fihciers Main, nous avons écrit comme dit précédemment ceux de Ares et Demeter interactive. Cependant, pour respecter au mieux la consigne lue dans le portail nous avons fait 6 fichiers Main :
    - AresMain et DemeterMain, qui permettent de jouer une partie en mode interactive en entrant la largeur et la hauteur de la Board, le nombre de joueurs, etc, une fois "l'application" lancé, ce sont les fichiers main que l'on a rédigé en premier
    - AresConsoleMain et DemeterConsoleMain, les 2 fichiers permettant d'entrer directement la taille de la board avec le nombre de joueurs directement dans le terminal, tel que c'est demandé pour le rendu ("Ces jar s’exécuteront de manière interactive. Typiquement, pour lancer ARES sur un plateau 10x14 avec 4 joueurs : java -jar jar/ares.jar 10 14 4")
    - AresRandomMain et DemeterRandomMain, les fichiers executant les versions implémentant le randomListChooser qui nous est fourni, malheuresement non fonctionnel

### Difficultés restant à résoudre

La principale difficulté restante à résoudre pour que notre projet soit complètement conforme aux attentes du rendu final que nous avons rencontré est l'implémentation des versions random. En effet, après de multiples essais pour implémenter la version random de ces jeux, nous n'avons pas réussi à le faire. Nous allons laissé les fichiers prouvant notre avancement concernant le rendu attendu 

# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et avant de quitter la salle. 

Pour chaque semaine on y trouvera :
- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## Semaine 1

### Ce qui a été réalisé

Diagramme UML du plateau et des tuiles réalisés. Reflexion sur les diagrammes UML des jeux avec les ressources, joueurs, batiments en fonction des jeux.

### Difficultés rencontrées

Les difficultés recontrées sont concernant la modification du code, en particulier quand on veut ajouter des choses comme des tuiles, ressources etc. Difficultés à penser comment modéliser le code en sachant que des extensions peuvent être ajouter.

### Objectifs pour la semaine

Réaliser le code des tuiles, qui ne dependent pas de Demeter ou de Arès. Perfectionner le diagramme UML.

## Semaine 2

### Ce qui a été réalisé

Perfection de l'UML, qui est désormait terminé pour le livrable 1. Début du codage de la classe Board et des Tuiles.

### Difficultés rencontrées

Les difficultés rencontrés sont la répartition des méthodes et le placement des méthodes dans les différentes classes. C'est à dire trouver l'emplacement judicieux de la méthode.

### Objectifs pour la semaine

Continuer la rédaction du code et continuer l'UML.

## Semaine 3

### Ce qui a été réalisé

Ajout de plusieurs méthodes sur la classe Board avec Ismael et Louis, modification des constructeurs des ressources. Continuité de la rédaction de Tile. Fin de la redaction des ressources.

### Difficultés rencontrées

Redaction des contructeurs des ressources, et modelisation de Tile. Modelisation et comment réaliser et afficher la Board, reflexion sur les méthodes à utiliser pour bien répartir la tache de chaque méthodes pour la Board, ainsi que sur le placement des tuiles.

### Objectifs pour la semaine

Finir la doc, completer le code manquant pour la Board et les Tiles. Redaction des tests pour les différentes méthodes des différentes classes.

## Semaine 4

### Ce qui a été réalisé

Modification sur la méthode de fabrication de la Board, modification et résolution des commandes pour l'éxecution des tests, début de la reflexion pour les batiments et de l'UML

### Difficultés rencontrées

Temps d'éxecution pour creer une Board, la méthode de création doit être retravaillé 

### Objectifs pour la semaine

Faire l'UML pour les batiments, finir de corriger la génération de Board

## Semaine 5

### Ce qui a été réalisé

Fin de l'UML, reflexion et modification de l'UML déjà existant. Début de la rédaction des différentes classes. Modifiacation sur la classe Building qui avait été commencé.

### Difficultés rencontrées

Les difficutés rencontrées sont concernant l'évolution des différents batiments, et la visulation des actions, c'est à dire ou les placer selon les différentes classes

### Objectifs pour la semaine

Finir la rédaction des classes représentées dans l'UML

## Semaine 6

### Ce qui a été réalisé

Corrections et reflexions sur les Buildings et leurs héritages, correction de la fonction generateBoard qui fesait que certaines tuiles terrestres étaient entourés uniquement de tuiles mer sur les bordures de la Board, correction de certains test, reflexions sur la représentation du HashMap pour les tests canBuildDuringTheGame, ou l'on vérifie les ressources du player.

### Difficultés rencontrées

Le non passage des tests canBuildDuringTheGame, le changement de la methode pour générer la board

### Objectifs pour la semaine

Concrétiser la représentation des batiments dans la board, passer les tests de canBuild pour les batiments, réaliser le port et les tests qui lui sont associés

## Semaine 7

### Ce qui a été réalisé

Nous avons continuer ce qu'il était demandé pour le livrable 2, nous avons bien avancé. Cependant ils nous manquent encore la trace demandé du terminal, pour qu'elle correspond au mail que nous avons reçu. Nous avons réussi à corriger l'erreur pour canBuild, avec le passage des tests de canBuild pour les différentes classes.

### Difficultés rencontrées

L'affichage correct dans la Board des différents batiments, l'affichage du hashmap dans le terminal.

### Objectifs pour la semaine

Finir le travail demandé pour le livrable 2

## Semaine 8

### Ce qui a été réalisé

Récapitulatif du projet pour le livrable 3, complétion de méthodes canBuild, canBuildAt, canUpgrade pour les différentes building,
dans le board et testés dans le main. 

### Difficultés rencontrées

Les îles et leur modélisation, en particulier pour le port

### Objectifs pour la semaine

Faire l'UML pour le livrable 3, commencer la rédaction des classes et des méthodes

## Semaine 9

### Ce qui a été réalisé

Completion du l'UML du livrable 3 et du projet, debut de redaction de la classe game pour le livrable 3, rectification et ajout de tests sur certaines méthodes, en particulier sur la classe port

### Difficultés rencontrées

Redaction des tests pour le port

### Objectifs pour la semaine

Continuer ce qui a été commencer durant cette séance
+Régler le problème des différences de code dans canBuildPort (attributs différents qui empêche la factorisation)

## Semaine 10

### Ce qui a été réalisé

Organisation des tâches, redaction de tests dans port, avancement du code dans Ares, Game et Demeter.

### Difficultés rencontrées

Pas de difficultés rencontrées lors de cette séance.

### Objectifs pour la semaine

Faire une méthode harvest dans player, check playTurn dans Ares, continuer les classes ARES et DEMETER

## Semaine 11

### Ce qui a été réalisé

Fin de la redaction des différentes fonctions necessaires à la réalisation du fichier main pour les livrables, début de redaction des fichiers main pour les livrables et modifications apportés aux fonctions qu'implemente le main.

### Difficultés rencontrées

Passer du gros switch case à une interface pour les actions, idéalement à temps pour le rendu du livrable 3

### Objectifs pour la semaine

Finir les fichiers main pour le rendu du livrable 3 et continuer la réalisation du livrable 4

## Semaine 12

### Ce qui a été réalisé

Avancement sur l'interface des actions

### Difficultés rencontrées

Pas de difficultés rencontrés spécialement lors de cette séance.

### Objectifs pour finaliser le projet

Mettre en place l'interface, finir la redaction des jeux, en particulier le déroulement, créé une version interactive qui est déjà presque terminée, et une version avec des choix random. Bien veiller à respecter ce qui est attendu pour le rendu.

## Semaine 13

### Ce qui a été réalisé

Méthode harvest dans Player

### Difficultés rencontrées

Pas de difficultés rencontrés spécialement lors de cette séance.

### Objectifs pour finaliser le projet

Mettre en place l'interface, finir la redaction des jeux, en particulier le déroulement, créé une version interactive qui est déjà presque terminée, et une version avec des choix random. Bien veiller à respecter ce qui est attendu pour le rendu.

## Semaine 14

### Ce qui a été réalisé

Finalisation de l'interface, petits soucis restant à résoudre. Ajout de méthode dans Player pour la réalisation des actions.

### Difficultés rencontrées

Pas de difficultés rencontrés spécialement lors de cette séance.

### Objectifs pour finaliser le projet

Finir de rédiger les choses suivantes pour finir le projet :

- makefile
- AresMain
- AresRandomMain
- DemeterMain
- DemeterRandomMain
- Ares
- Demeter
- UML
- Test (mention TODO dans les classes de tests des tests des actions non fini) (ajouter les tests des fonctions ajouté comme dans Player etc) (faire des tests avec testinput)