ElectricityBillingSystemWeb (Eclipse Dynamic Web Project)
-------------------------------------------------------

This is a Java web version of the Electricity Billing System using JSP and Servlets,
configured to use a MySQL database.

How to run (Eclipse + Tomcat):
1. Install Apache Tomcat and add it to Eclipse (Servers view).
2. Import this project into Eclipse: File -> Import -> Existing Projects into Workspace -> Select the project folder.
3. Add MySQL JDBC driver (Connector/J) to the project:
   - Download the MySQL Connector/J JAR from https://dev.mysql.com/downloads/connector/j/
   - Copy the jar into WebContent/WEB-INF/lib/ (create lib folder) OR add it to project's Build Path.
4. Create the database and table. Run the SQL in 'create_db.sql' using MySQL client or phpMyAdmin:

   CREATE DATABASE electricitydb;
   USE electricitydb;
   CREATE TABLE bills (
     id INT AUTO_INCREMENT PRIMARY KEY,
     customer_name VARCHAR(200),
     address VARCHAR(500),
     units DOUBLE,
     total_amount DOUBLE,
     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
   );

5. Edit WebContent/WEB-INF/db.properties and set your DB username/password if different.
6. Right-click the project -> Run As -> Run on Server -> Choose Tomcat.
7. Open browser: http://localhost:8080/ElectricityBillingSystemWeb/

Notes:
- Make sure the Connector/J version is compatible with your MySQL and Tomcat.
- If you prefer using a connection pool, you can configure Tomcat's DataSource and look it up via JNDI.
