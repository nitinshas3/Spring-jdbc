# Spring JDBC Example

A simple Spring Boot project demonstrating how to use Spring JDBC with JdbcTemplate for database operations.

## 🚀 Features

- Spring Boot integration with JDBC
- Uses JdbcTemplate for SQL queries
- Maven build setup (pom.xml)
- Example CRUD operations

## 📂 Project Structure

```text
Spring-jdbc/
 ├── src/
 ├── pom.xml
 ├── notes.md
 ├── .gitignore
 └── README.md
```

## ⚙️ Setup

### Clone the repo

```
git clone https://github.com/nitinshas3/Spring-jdbc.git
cd Spring-jdbc
```

### Configure Database

Update `application.properties` with your DB details:

```
spring.datasource.url=jdbc:mysql://localhost:3306/testdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

### Build & Run

```
mvn spring-boot:run
```

## 📝 Example Usage

```
@Autowired
private JdbcTemplate jdbcTemplate;

// Insert
jdbcTemplate.update("INSERT INTO student(id, name, course) VALUES (?, ?, ?)", 1, "Nitin", "Backend");

// Read
Student s = jdbcTemplate.queryForObject(
    "SELECT * FROM student WHERE id=?",
    new Object[]{1},
    new BeanPropertyRowMapper<>(Student.class)
);

// Update
jdbcTemplate.update(
    "UPDATE student SET course=? WHERE id=?",
    "Spring Boot",
    1
);

// Delete
jdbcTemplate.update(
    "DELETE FROM student WHERE id=?",
    1
);
```

## 📖 Notes

See `notes.md` for additional explanations.

This project is meant for learning JDBC with Spring Boot.

## 📜 License

This project is open-source. Feel free to use and modify.