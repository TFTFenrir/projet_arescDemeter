all : ares_random ares_interactive demeter_random demeter_interactive

clean : 
	rm -Rf classes
	rm -Rf docs
	rm -f Ares_Random.jar Ares_Interactive.jar Demeter_Random.jar Demeter_Interactive.jar
	
docs : 
	javadoc -sourcepath src -subpackages game game_util play -d docs

classes :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes

tests :
	javac -classpath junit-console.jar:classes test/game_util/*.java test/game/*.java test/game_util/actions/*.java test/game_util/building/*.java test/game_util/resource/*.java  -d classes
	java -jar junit-console.jar -classpath test:classes -scan-classpath

ares_random :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.AresRandomMain
	jar cvfe Ares_Random.jar play.AresRandomMain -C classes .
	java -jar Ares_Random.jar

ares_interactive :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.AresMain
	jar cvfe Ares_Interactive.jar play.AresMain -C classes .
	java -jar Ares_Interactive.jar

demeter_random :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterRandomMain
	jar cvfe Demeter_Random.jar play.DemeterRandomMain -C classes .
	java -jar Demeter_Random.jar

demeter_interactive :
	javac -sourcepath src src/game/*.java src/game_util/*.java src/play/*.java -d classes
	java -classpath classes play.DemeterMain
	jar cvfe Demeter_Interactive.jar play.DemeterMain -C classes .
	java -jar Demeter_Interactive.jar




