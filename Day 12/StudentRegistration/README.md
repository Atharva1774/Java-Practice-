# Academy Student Registration (JSP + Servlet + MySQL)

Needs: JDK 17+, Apache Tomcat 10.1, MySQL 8, Maven (or an IDE with Maven support).

1. Run `database.sql` in MySQL Workbench or the mysql client.
2. Set your MySQL password in `src/main/java/com/academy/util/DBConnection.java`.
3. Import as a Maven project (Eclipse: File > Import > Existing Maven Projects) and run on Tomcat 10.1,
   or run `mvn clean package` and copy `target/StudentRegistration.war` to Tomcat's `webapps` folder.
4. Open http://localhost:8080/StudentRegistration/register

Tomcat 9: replace `jakarta.servlet` imports with `javax.servlet`, use the `javax.servlet-api` 4.0.1
dependency in pom.xml, and change web.xml to version 4.0 (namespace http://xmlns.jcp.org/xml/ns/javaee).

## Test cases
| Input | Expected |
|---|---|
| All valid | Saved once, redirected to list |
| Blank field | Rejected |
| Age 15 or 101 | Rejected |
| Same email again | "Already registered" error |
| MySQL stopped | Database error message |
