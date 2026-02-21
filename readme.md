## TP 5 RENDU SUR LE JEU BATAILLE NAVALE
## MUTAGOMA BORIS

Le tp consiste a developper le jeu de bataille navale qui est une jeu qui prend <br>
qui prend une grille avec des bateaux et l attaquant doit tirer sur les bateau <br>
il gagne si il reussit a tous les elimener<br>

### Generer la doc : 
javadoc -sourcepath src -subpackages battleship -d docs

### Compilation des classes :
javac -sourcepath src src/battleship/*.java -d classes

### Execution du Programme : 
java -classpath classes battleship.BattleShipMain

### Compilation des test : 
javac -classpath junit-console.jar:classes test/battleship/BoardTest.java

### Execution des test : 
java -jar junit-console.jar -classpath test:classes -select-class battleship.BoardTest

### Generation des jar : 
jar cvfe appli.jar battleship.BattleShipMain -C classes .
### Execution du jar :
java -jar appli.jar

