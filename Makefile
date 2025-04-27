all : ares.jar demeter.jar ares_random.jar demeter_random.jar 

clean : 
	rm -Rf classes
	rm -Rf docs
	rm -f Ares_Random.jar Ares_Interactive.jar Demeter_Random.jar Demeter_Interactive.jar
	
docs : 
	javadoc -sourcepath src -subpackages game game_util play -d docs

cls :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes

tests :
	javac -classpath junit-console.jar:classes test/game_util/*.java test/game/*.java test/game_util/actions/*.java test/game_util/building/*.java test/game_util/resource/*.java  -d classes
	java -jar junit-console.jar -classpath test:classes -scan-classpath

ares_random :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.AresRandomMain

ares :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.AresMain

demeter_random :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterRandomMain

demeter :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterMain

ares.jar : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.AresMain
	jar cvfe ares.jar play.AresMain -C classes .
	java -jar ares.jar 

demeter.jar : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterMain
	jar cvfe demeter.jar play.DemeterMain -C classes .
	java -jar demeter.jar

ares_random.jar : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.AresRandomMain
	jar cvfe Ares_Random.jar play.AresRandomMain -C classes .
	java -jar Ares_Random.jar

demeter_random.jar : classes
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterRandomMain
	jar cvfe Demeter_Random.jar play.DemeterRandomMain -C classes .
	java -jar Demeter_Random.jar

#Version attendue pour les jar :

aresConsole.jar :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.AresConsoleMain
	jar cvfe ares.jar play.AresConsoleMain -C classes .
	java -jar ares.jar 10 14 4

demeterConsole.jar :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterConsoleMain
	jar cvfe demeter.jar play.DemeterConsoleMain -C classes .
	java -jar demeter.jar