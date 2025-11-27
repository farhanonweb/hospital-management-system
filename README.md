# 🏥 Hospital Management System – Spring Boot + PostgreSQL

A complete **Hospital Management System** built using **Spring Boot**, **Java 21**,  
**Spring Data JPA**, **Hibernate ORM**, and **PostgreSQL**.  
This backend application demonstrates enterprise-level design including  
advanced JPA queries, pagination, projections, entity relationships,  
fetch optimization, and update operations.

---

## 🚀 Features

### ✔ Core Functionalities
- Patient Management
- Doctor Management
- Department Management
- Appointment Management
- Insurance Records

### ✔ Data Operations (Implemented)
- Standard CRUD using Spring Data JPA
- Query Methods (Derived Queries)
- JPQL Queries
- Native SQL Queries
- DTO-Based Projections
- Pagination & Sorting
- Update queries with `@Modifying`
- Join Fetch for N+1 fix

### ✔ Entity Relationships (JPA/Hibernate)
- `@OneToMany`
- `@ManyToOne`
- `@OneToOne`
- `@ManyToMany`
- `CascadeType` usage
- `FetchType.LAZY` and `FetchType.EAGER` handling

---

## 🛠 Tech Stack

| Layer | Technology |
|-------|------------|
| Backend | Spring Boot 3.5.7 |
| Language | Java 21 |
| ORM | JPA / Hibernate |
| Database | PostgreSQL |
| Build Tool | Maven |
| Utility | Lombok |
| Testing | Spring Boot Test |

---

## 📂 Project Structure

```
hospitalManagement/
│
├── src/
│   ├── main/java/com/SpringBootLearning/Works/hospitalManagement/
│   │   ├── dto/
│   │   │   └── BloodGroupCountResponseEntity.java
│   │   │
│   │   ├── entity/
│   │   │   ├── Patient.java
│   │   │   ├── Doctor.java
│   │   │   ├── Department.java
│   │   │   ├── Appointment.java
│   │   │   ├── Insurance.java
│   │   │   └── type/
│   │   │       └── BloodGroupType.java
│   │   │
│   │   ├── repository/
│   │   │   ├── PatientRepository.java
│   │   │   ├── DoctorRepository.java
│   │   │   ├── DepartmentRepository.java
│   │   │   ├── AppointmentRepository.java
│   │   │   └── InsuranceRepository.java
│   │   │
│   │   ├── service/
│   │   │   ├── PatientService.java
│   │   │   ├── InsuranceService.java
│   │   │   └── AppointmentService.java
│   │   │
│   │   └── HospitalManagementApplication.java
│   │
│   ├── resources/
│   │   ├── application.properties
│   │   └── data.sql
│   │
│   └── test/java/com/SpringBootLearning/Works/hospitalManagement/
│       ├── PatientTests.java
│       ├── InsuranceTests.java
│       └── HospitalManagementApplicationTests.java
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── HELP.md
└── .gitignore
```

---

## 🧠 Advanced Query Implementations
(Real queries from **PatientRepository**)

### 🔹 1. JPA Query Method (Exact Match)
```java
Patient findByName(String name);
```

### 🔹 2. Derived Query (OR Condition)
```java
List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
```

### 🔹 3. JPQL Query
```java
@Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
List<Patient> findByBloodGroup(BloodGroupType bloodGroup);
```

### 🔹 4. JPQL with Named Parameter
```java
@Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate")
List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);
```

### 🔹 5. DTO Projection (Most Powerful Feature)
```java
@Query("SELECT new com.SpringBootLearning.Works.hospitalManagement.dto.BloodGroupCountResponseEntity
       (p.bloodGroup, COUNT(p))
       FROM Patient p GROUP BY p.bloodGroup")
List<BloodGroupCountResponseEntity> countEachBloodGroupType();
```

### 🔹 6. Native SQL + Pagination
```java
@Query(value = "SELECT * FROM patient", nativeQuery = true)
Page<Patient> findAllPatients(Pageable pageable);
```

### 🔹 7. Update Query (Modifying + @Transactional)
```java
@Transactional
@Modifying
@Query("UPDATE Patient p SET p.name = :name WHERE p.id = :id")
int updateNameWithId(String name, Long id);
```

### 🔹 8. Join Fetch to Solve N+1
```java
@Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
List<Patient> findAllPatientWithAppointment();
```

---

## ⚙️ How to Run the Project

### 1️⃣ Configure PostgreSQL in `application.properties`
```
spring.datasource.url=jdbc:postgresql://localhost:5432/hospitalDB
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true 

spring.jpa.defer-datasource-initialization=true
spring.sql.init.mode=always
spring.sql.init.data-locations=classpath:data.sql



### 2️⃣ Build the project
```
mvn clean install
```

### 3️⃣ Run the project
```
mvn spring-boot:run
```

App will run at:  
👉 http://localhost:8080

---

## 👨‍💻 Developer

**Built and customized by Farhan Gheri — Hospital Management System.**

