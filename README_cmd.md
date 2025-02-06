## Pour exécuter l'ensemble de ces lignes de commande, il faut être dans le dossier du projet.

## Génération de la documentation 

```javadoc -sourcepath src -subpackages game_util -d docs```

## Compilation 

```javac -sourcepath src src/game_util/*.java -d classes```

## Compilation des tests

```javac -classpath junit-console.jar:classes test/game_util/*.java test/game_util/tile/*.java test/game_util/tile/aquatique/*.java test/game_util/tile/terrestre/*.java test/game_util/resource/*.java -d classes```

## Exécution des tests

```java -jar junit-console.jar -classpath test:classes -scan-classpath```

## Exécution du programme

```java -classpath classes game_util.Main```

## Création d'un jar exécutable

```jar cvfe Livrable_1.jar game_util.Main -C classes .```

## Exécution du fichier jar

```java -jar Livrable_1.jar```