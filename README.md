# Health Care Nutrition - Java Full Stack (Spring Boot)

This workspace contains a Spring Boot application with signup/login backed by MySQL.

Features

- Signup page: `/signup` (persists new users to the DB)
- Login page: `/login` (authenticates against DB)
- Protected dashboard: `/dashboard` (requires login)
- Nutrition API: `POST /api/nutrition/calculate`

Prerequisites

- Java 17 or later
- Maven (or use IDE Maven support)
- MySQL server

Execution steps

1. (Optional) Install local MySQL connector JAR to your local Maven repo if needed. The project is configured to use version `9.2.0` by default. Replace the path if you're using a different jar location:

```powershell
mvn install:install-file -Dfile="src\main\resources\mysql-connector-j-9.2.0.jar" -DgroupId=com.mysql -DartifactId=mysql-connector-j -Dversion=9.2.0 -Dpackaging=jar
```

If you have a jar at another path, replace `-Dfile` and `-Dversion` to match that file.

2. Create the database (example):

```bash
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS \`jdbc\` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
```

3. Set environment variables to hide credentials (recommended):

PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/jdbc"
$env:DB_USER = "root"
$env:DB_PASS = "mani"
```

bash:

```bash
export DB_URL="jdbc:mysql://localhost:3306/jdbc"
export DB_USER=root
export DB_PASS=mani
```

4. Run the application:

PowerShell / bash:

```powershell
mvn spring-boot:run
```

Or build the jar and run:

```powershell
mvn clean package
java -jar target/health-care-nutrition-1.0.0.jar
```

If Maven is not on PATH, use the local Maven executable installed to `tools/apache-maven-3.9.7`:

```powershell
.\tools\apache-maven-3.9.7\bin\mvn.cmd spring-boot:run
```

Or build and run with local Maven:

```powershell
.\tools\apache-maven-3.9.7\bin\mvn.cmd clean package -DskipTests
java -jar target/health-care-nutrition-1.0.0.jar
```

5. Open the UI:

- Signup: http://localhost:8080/signup
- Login: http://localhost:8080/login
- Dashboard: http://localhost:8080/dashboard

Notes & troubleshooting

- Hibernate (`spring.jpa.hibernate.ddl-auto=update`) will create/update the `users` table automatically.
- If `mvn` is not found, install Maven and add it to PATH.
- If DB connection fails, verify MySQL is running and `DB_URL`/credentials are correct.
- If port 8080 is in use, change `server.port` in `src/main/resources/application.properties`.
- If Maven cannot resolve the MySQL connector, install your local JAR with matching `groupId:artifactId:version` or update `pom.xml`.

If you want, I can update `pom.xml` to reference your local connector version `9.7.0` or add a SQL script that creates the `users` table explicitly.
