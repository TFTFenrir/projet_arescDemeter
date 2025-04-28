all : ares demeter ares_sans_console demeter_sans_console

clean : 
	rm -Rf classes
	rm -Rf docs
	rm -f ares_sans_console.jar demeter_sans_console.jar ares_random.jar demeter_random.jar ares.jar demeter.jar
	rm -f *.zip
	rm -Rf .vscode

docs : 
	javadoc -sourcepath src -subpackages game game_util play -d docs

cls :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes

tests :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes 
	javac -classpath junit-console.jar:classes test/game_util/*.java test/game/*.java test/game_util/actions/*.java test/game_util/building/*.java test/game_util/resource/*.java  -d classes
	java -jar junit-console.jar -classpath test:classes -scan-classpath

aresRandom :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/AresRandomMain.java -d classes
	java -classpath classes play.AresRandomMain

demeterRandom :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterRandomMain

aresSansConsole :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/AresSansConsoleMain.java -d classes
	java -classpath classes play.AresSansConsoleMain

demeterSansConsole :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/DemeterSansConsoleMain.java -d classes
	java -classpath classes play.DemeterSansConsoleMain

#Version bonus du rendu de jar :

ares_sans_console : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/AresSansConsoleMain.java -d classes
	jar cvfe ares_sans_console.jar play.AresSansConsoleMain -C classes .

demeter_sans_console : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/DemeterSansConsoleMain.java -d classes
	jar cvfe demeter_sans_console.jar play.DemeterSansConsoleMain -C classes .

ares_random : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	jar cvfe Ares_Random.jar play.AresRandomMain -C classes .
	
demeter_random : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	jar cvfe Demeter_Random.jar play.DemeterRandomMain -C classes .

#Version attendue pour les rendus de jar :

ares :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/AresMain.java -d classes
	jar cvfe ares.jar play.AresMain -C classes .

demeter :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/DemeterMain.java -d classes
	jar cvfe demeter.jar play.DemeterMain -C classes .