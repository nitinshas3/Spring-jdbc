# Spring Boot Data, JDBC and JPA Notes

For database projects in Spring Boot, we usually create project using:

# Spring Initializr

Dependencies can include:

- Spring Web
- Spring JDBC
- Spring Data JPA
- H2 Database
- PostgreSQL Driver

---

# H2 Database

H2 is mainly used for:

- Small projects
- Testing
- Learning

It is:

# In-Memory Database

meaning data stays temporarily in memory.

Very fast and easy setup.

---

# Real Databases

For databases like:

- PostgreSQL
- MySQL

we need configuration.

These details are written in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/test
spring.datasource.username=postgres
spring.datasource.password=1234
```

Without Spring, in plain JDBC we would write:

```
DriverManager.getConnection(url, username, password);
```

But Spring automatically reads properties and configures connection.

---

# @Scope

`@Scope` defines Bean object behavior.

By default:

# Singleton Scope

Only one object created and shared everywhere.

Example:

```
@Component
@Scope("singleton")
```

If we use:

# Prototype Scope

```
@Component
@Scope("prototype")
```

then every request gets new object.

---

# Spring JDBC

Spring provides:

# JdbcTemplate

to reduce JDBC boilerplate code.

Instead of manually writing:

- Driver loading
- Connection creation
- Statement handling
- Closing connection
- try-catch-finally

JdbcTemplate handles all automatically.

We mainly write:

- SQL Queries
- Mapping logic

---

# JdbcTemplate Automates

- Connection open/close
- PreparedStatement creation
- Parameter binding
- Exception handling
- Resource cleanup
- Query execution

---

# Plain JDBC Problems

In plain JDBC we must manually:

- Open Connection
- Close Connection
- Close ResultSet
- Close Statement
- Handle SQLException
- Write repetitive boilerplate

Spring removes this extra work.

---

# Dependency Injection of JdbcTemplate

`JdbcTemplate` itself is a Spring Bean.

We inject it using:

# @Autowired

Injection can happen using:

- Field Injection
- Setter Injection
- Constructor Injection

Example:

```
@Autowired
private JdbcTemplate template;
```

or

```
public AlienRepo(JdbcTemplate template){
    this.template = template;
}
```

Any one injection method is enough.

---

# Insert / Update Operations

For CREATE, UPDATE, DELETE we use:

```
template.update()
```

Example:

```
String sql = "insert into alien values(?,?,?)";
template.update(sql, 1, "Nitin", "Java");
```

Similar to:

```
executeUpdate()
```

in normal JDBC.

---

# Reading Data

For SELECT queries we use:

```
template.query()
```

or

```
template.queryForObject()
```

---

# RowMapper

When database rows come, they must convert into Java objects.

Spring uses:

# RowMapper

RowMapper maps:

```text
Database Row → Java Object
```

automatically.

---

Without RowMapper:

```
while(rs.next()){
}
```

manual looping needed.

But RowMapper internally:

- Iterates rows
- Reads columns
- Creates objects
- Returns list

So boilerplate reduces heavily.

---

# Main Idea

- JdbcTemplate simplifies JDBC
- Spring handles DB configuration
- application.properties stores DB details
- RowMapper converts rows to objects
- `template.update()` used for insert/update/delete
- `template.query()` used for reading data
- Spring reduces boilerplate and repetitive JDBC code