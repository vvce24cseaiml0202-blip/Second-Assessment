SIMPLE CALCULATOR MAVEN PROJECT

Import into Eclipse:
1. Extract this ZIP into a NEW folder.
2. Eclipse > File > Import > Maven > Existing Maven Projects.
3. Browse to the extracted simple-calculator-jenkins folder.
4. Select pom.xml and click Finish.

Run tests: Right-click project > Run As > Maven test.
Create JAR: Run As > Maven build... and enter: clean package

Requirement: JDK 17.
Expected: 5 tests, 0 failures, 0 errors.
JAR: target/simple-calculator-1.0.jar

Jenkins: Configure tool names Maven and JDK17.
The included Jenkinsfile uses Linux shell commands (sh).
