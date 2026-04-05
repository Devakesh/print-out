# Printout Web Application

A simple Spring Boot web application that accepts user input through a web form, displays it back, and saves it to a MySQL database with a timestamp.

## Features

- Web-based interface with HTML form
- Takes single string input from user
- Displays the input back on the web page
- Saves data to MySQL with automatic timestamp
- Built with Spring Boot and Thymeleaf
- Embedded Tomcat server (no external server needed)

## Prerequisites

Before running this application, ensure you have:

1. **Java JDK 17 or higher** installed
   ```bash
   java -version
   ```

2. **Maven** installed (for building the project)
   ```bash
   mvn -version
   ```

3. **MySQL** running on your machine
   ```bash
   mysql --version
   ```

## Setup Instructions

### Step 1: Create the Database

Run the SQL script to create the database and table:

```bash
mysql -u root -p < database_setup.sql
```

Or manually in MySQL:
```sql
SOURCE database_setup.sql;
```

### Step 2: Configure Database Credentials

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=
```

Change the username and password to match your MySQL configuration.

Note: If using a different MySQL port, update the URL accordingly:
```properties
spring.datasource.url=jdbc:mysql://localhost:3307/printout_app?useSSL=false&serverTimezone=UTC
```

### Step 3: Build the Application

```bash
mvn clean package
```

This creates an executable JAR file in the `target/` directory.

### Step 4: Run the Application

```bash
java -jar target/printout-webapp-1.0.0.jar
```

Or run directly with Maven:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Usage

1. Open your browser and navigate to: `http://localhost:8080`
2. Enter your text in the input field
3. Click "Submit & Print"
4. You'll be taken to a result page showing:
   - Your entered data
   - The timestamp when it was saved
   - The record ID
5. Click "Enter New Data" to submit another entry

## Database Schema

The application uses a single table (created automatically by Hibernate or via SQL):

```sql
CREATE TABLE user_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data TEXT NOT NULL,
    created_at DATETIME NOT NULL
);
```

## Project Structure

```
project-2/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── printout/
│   │   │               ├── PrintoutWebApplication.java
│   │   │               ├── controller/
│   │   │               │   └── PrintoutController.java
│   │   │               ├── entity/
│   │   │               │   └── UserData.java
│   │   │               └── repository/
│   │   │                   └── UserDataRepository.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── printout.html
│   │           └── result.html
├── database_setup.sql
├── pom.xml
└── README.md
```

## Troubleshooting

**Error: "Connection refused"**
- Ensure MySQL is running: `sudo service mysql start` (Linux) or check MySQL service on Windows
- Verify the port (default: 3306) is correct
- Check that the `printout_app` database exists

**Error: "Access denied for user"**
- Check your database credentials in `application.properties`
- Ensure the MySQL user has permissions:
  ```sql
  GRANT ALL ON printout_app.* TO 'root'@'localhost';
  FLUSH PRIVILEGES;
  ```

**Error: "Port 8080 already in use"**
- Stop the other application using port 8080, or
- Change the port in `application.properties`:
  ```properties
  server.port=8081
  ```

**Table not found**
- The application uses `spring.jpa.hibernate.ddl-auto=update` which auto-creates tables
- Ensure the database exists and the user has CREATE privileges
- Or manually create the table using the schema above

## Verification

To verify your data was saved:

```bash
mysql -u root -p printout_app
```

Then run:
```sql
SELECT * FROM user_data;
```

You should see all the entries you've submitted through the web form.

## License

Free to use and modify.
