# HQLDemo (fsadexam)

This project demonstrates using Hibernate HQL on a `Service` entity. It inserts records and updates fields (Name and Status) using HQL named parameters.

Project structure:
- `src/main/java/com/klef/fsad/exam/Service.java` - the JPA entity
- `src/main/java/com/klef/fsad/exam/ClientDemo.java` - demo client (inserts, updates, lists)
- `src/main/resources/hibernate.cfg.xml` - Hibernate configuration (DB connection)

Database
- Database name: `fsadexam` (must exist on your local MySQL)
- Current DB credentials in `hibernate.cfg.xml`: username `root`, password `Sasi13@135`.
  Update these values to match your local environment.

How to run
1. From project root (`HQLDemo`), build and run with Maven:

```bash
mvn clean compile exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

2. The program will:
  - insert two Service records
  - update the Service with ID=1 using an HQL update with named parameters
  - print all services from DB

Notes
- `hbm2ddl.auto=update` in `hibernate.cfg.xml` lets Hibernate create/update tables automatically.
- If your MySQL server requires TLS or other connection flags, update the JDBC URL in `hibernate.cfg.xml`.
- The project uses `javax.persistence` API (compatible with Hibernate 5.x in this project).
