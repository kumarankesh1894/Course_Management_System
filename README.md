# Course Management System REST API

A production-grade **Spring Boot REST API** for managing training
institute courses. The project follows **layered architecture, DTO
patterns, validation, pagination, and global exception handling**.

## Tech Stack

-   Spring Boot
-   Spring Web
-   Spring Data JPA
-   MySQL
-   Lombok
-   ModelMapper
-   Bean Validation
-   Maven

------------------------------------------------------------------------

# System Architecture

Client (Postman) ↓ Controller Layer ↓ Service Layer ↓ Repository Layer ↓
MySQL Database

### Layer Responsibilities

  -----------------------------------------------------------------------
  Layer                Responsibility
  -------------------- --------------------------------------------------
  Controller           Handles HTTP requests, validates DTOs, returns
                       ApiResponse

  Service              Business logic and DTO ↔ Entity mapping

  Repository           Data access using JpaRepository

  DTO                  Data transfer objects between client and service

  Entity               JPA-mapped database object
  -----------------------------------------------------------------------

------------------------------------------------------------------------

# API Endpoints

Base URL

/api/course

  -----------------------------------------------------------------------------------------------------
  Method          Endpoint                                             Description
  --------------- ---------------------------------------------------- --------------------------------
  POST            /api/course/saveCourse                               Create a new course

  GET             /api/course/{id}                                     Fetch a course by ID

  GET             /api/course/courses?pageNo=0&pageSize=10&sortBy=id   Get paginated courses

  PUT             /api/course/updateCourse/{id}                        Update an existing course

  DELETE          /api/course/deleteCourse/{id}                        Delete a course
  -----------------------------------------------------------------------------------------------------

------------------------------------------------------------------------

# Example Request

POST /api/course/saveCourse

``` json
{
  "title": "Spring Boot Mastery",
  "description": "Full REST API course",
  "instructor": "Rahul Sharma",
  "duration": 40,
  "price": 1999.00
}
```

------------------------------------------------------------------------

# Example Success Response

``` json
{
  "success": true,
  "message": "Course Created Successfully",
  "data": {
    "id": 1,
    "title": "Spring Boot Mastery",
    "description": "Full REST API course",
    "instructor": "Rahul Sharma",
    "duration": 40,
    "price": 1999.00,
    "createdAt": "2026-03-07T14:30:00"
  }
}
```

------------------------------------------------------------------------

# ApiResponse Wrapper

All API responses follow the same structure.

``` java
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private T data;

}
```

------------------------------------------------------------------------

# Pagination Example

GET

/api/course/courses?pageNo=0&pageSize=5&sortBy=title

Returns the first 5 courses sorted by title.

------------------------------------------------------------------------

# Validation Rules

Validation annotations are applied on **CourseRequestDTO**.

  Field        Validation
  ------------ -----------------
  title        @NotBlank
  instructor   @NotBlank
  duration     @Min(1)
  price        @PositiveOrZero

Invalid input returns **400 Bad Request** with field level errors.

------------------------------------------------------------------------

# Exception Handling

Custom Exception

ResourceNotFoundException

Example response:

``` json
{
  "success": false,
  "message": "Course does not exist",
  "data": null
}
```

All exceptions are handled globally using:

@RestControllerAdvice

------------------------------------------------------------------------

# Project Structure

src/main/java/com/cms/CourseManagementSystem

config/ ModelMapperConfig.java

controller/ CourseController.java

dto/ CourseRequestDTO.java CourseResponseDTO.java

entity/ Course.java

exception/ ResourceNotFoundException.java GlobalExceptionHandler.java

payload/ ApiResponse.java

repository/ CourseRepository.java

service/ CourseService.java

service/impl/ CourseServiceImpl.java

CmsApplication.java

resources/ application.properties

------------------------------------------------------------------------

# How to Run

1.  Clone the repository

git clone `<repository-url>`{=html}

2.  Configure MySQL in application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/cms_db
spring.datasource.username=root spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update

3.  Run the application

mvn spring-boot:run

------------------------------------------------------------------------

# Author

Course Management System backend project built with **Spring Boot REST
API architecture**.
