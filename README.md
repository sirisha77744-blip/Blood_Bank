# Blood Bank Management System (No Database)

A simple Java 17 + Jakarta Servlet + JSP project. Donor and blood request data are kept in memory, so they reset when the application/server restarts.

## Run
1. Install JDK 17, Maven, and Apache Tomcat 10.1+.
2. From this folder run: `mvn clean package`
3. Copy `target/BloodBankManagementSystem.war` to Tomcat's `webapps` folder.
4. Start Tomcat and open `http://localhost:8080/BloodBankManagementSystem/`

## Admin login
Username: `admin`
Password: `admin123`

This is an educational demo. Do not use it to manage real medical or blood-supply operations.
