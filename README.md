# Student Management

Simple Spring Boot CRUD API for managing students.

## Run With H2

The default profile is `dev`, so the project runs without MySQL:

```powershell
.\mvnw.cmd spring-boot:run
```

Or run it explicitly:

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
```

Then open:

```text
http://localhost:8080/api/students
```

If the database is empty, it returns:

```json
[]
```

## Test Endpoints

Base URL:

```text
http://localhost:8080/api/students
```

CRUD endpoints:

- `GET /api/students`
- `GET /api/students/{id}`
- `POST /api/students`
- `PUT /api/students/{id}`
- `DELETE /api/students/{id}`

Example JSON for `POST` and `PUT`:

```json
{
  "firstName": "Sara",
  "lastName": "Alaoui",
  "email": "sara.alaoui@example.com",
  "phone": "0600000000",
  "department": "Computer Science"
}
```

## MySQL Profile

MySQL is optional and kept for the TP. Start MySQL first, then run:

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=mysql
```

Default MySQL database:

```text
student_management
```

If MySQL root has a password:

```powershell
$env:DB_PASSWORD="your_mysql_password"
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Eclipse

1. Open Eclipse.
2. Go to `File > Import > Maven > Existing Maven Projects`.
3. Select the `student-management` folder.
4. Click `Finish`.
5. Open `StudentManagementApplication.java`.
6. Run as `Java Application` or `Spring Boot App`.
