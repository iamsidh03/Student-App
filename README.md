



# Student App

This is a simple Spring Boot application that provides a REST API for managing student records. It allows you to perform basic CRUD (Create, Read, Update, Delete) operations on a student database.

## Technologies Used

  * **Java**
  * **Spring Boot**: Main application framework.
  * **Spring Web**: For building RESTful web services.
  * **Spring Data JPA**: For data persistence and communication with the database.
  * **MySQL**: The database used for storing student data (as indicated by the `mysql-connector-j` dependency).
  * **Lombok**: To reduce boilerplate code (like getters, setters, constructors).
  * **Maven**: For project build and dependency management.

## Project Structure

  * **`Students.java` (Model)**: Defines the `Students` entity with fields: `id`, `name`, `roll_no`, and `credits`.
  * **`StudentRepository.java` (Repository)**: An interface extending `JpaRepository` for database operations. Includes a custom query to find students by name.
  * **`StudentService.java` (Service)**: Contains the business logic for handling student operations.
  * **`StudentController.java` (Controller)**: Exposes the REST API endpoints to the client.

## Configuration

Before running the application, you must configure your database connection in the `src/main/resources/application.properties` file. Update the following properties with your MySQL database details:

```properties
spring.application.name=studentsapp

# MySQL Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
spring.datasource.username=your_username
spring.datasource.password=your_password

#Tells Hibernate to update the database schema automatically
spring.jpa.hibernate.ddl-auto=update
```

## API Endpoints

The application exposes the following REST API endpoints under the base path `/students`:

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/students/create` | Creates a new student. Expects a JSON body with student details. |
| `GET` | `/students/getAll` | Retrieves a list of all students. |
| `PUT` | `/students/update/{id}` | Updates an existing student identified by their `{id}`. |
| `DELETE` | `/students/delete/{id}` | Deletes a student identified by their `{id}`. |
| `GET` | `/students/getAll/{A}` | Retrieves a list of all students whose name starts with the letter(s) specified in `{A}`. |

### Example `Student` JSON Body

```json
{
    "name": "John Doe",
    "roll_no": 101,
    "credits": 30
}
```

## How to Run

1.  **Configure** the `application.properties` file as described above.
2.  **Build** the project using Maven:
    ```sh
    mvn clean install
    ```
3.  **Run** the application:
    ```sh
    mvn spring-boot:run
    ```
    Alternatively, you can run the `StudentsappApplication.java` file from your IDE.

The application will start, and the API will be available at `http://localhost:8080` (or the port specified in your properties).
