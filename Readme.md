# Spring Boot Security & Bootstrap CRUD Application

A role-based web application built with Spring Boot, Spring Security, and [Bootstrap](https://getbootstrap.com/docs/5.1/getting-started/introduction/). The application supports user authentication, role-based access control (`ADMIN` and `USER`), and full CRUD operations for managing users through a responsive Bootstrap interface.

## About Bootstrap Integration

[Bootstrap](https://getbootstrap.com/docs/5.1/getting-started/introduction/) is a front-end framework offering pre-designed HTML, CSS, and JavaScript components for building responsive, consistent user interfaces across desktops, tablets, and mobile devices. Key capabilities used in this application include:

* **Responsive Grid & Layout Utilities:** Adapts application pages across screen sizes using rows, columns, and spacing utilities.
* **Pre-Styled UI Components:** Provides ready-to-use navigation bars, tabs, tables, forms, buttons, and modals for creating, editing, and deleting user records without building styles from scratch.
* **Customization & Cross-Browser Consistency:** Maintains uniform visual styling and behavior across browsers while allowing tailored layout adjustments.

For reference, see the [Official Bootstrap Documentation](https://getbootstrap.com/docs/5.1/getting-started/introduction/) and the [GitHub Bootstrap Repository](https://github.com/twbs/bootstrap).

## Technologies Used

* **Java 17+**
* **Spring Boot** (Spring Web, Spring Security, Spring Data JPA)
* **Hibernate** (ORM)
* **MySQL** (Relational Database)
* **Thymeleaf** (Server-side template engine with Spring Security extras)
* **Bootstrap** (Responsive UI components, modals, tabs, and layout styling)
* **Maven** (Dependency management and build tool)

## Prerequisites

Before running the application, make sure you have the following installed:

* JDK 17 or higher
* Maven 3.8+
* MySQL Server

## Run Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/diva154/Springboot-security-bootstrap-crud.git
cd SpringBootSecurity

```

### 2. Configure the Database & Environment Variables

Create a MySQL database (e.g., `db_demo`) and set the required environment variables (or configure them in your `application.properties` / IDE run configuration):

```properties
DB_URL=jdbc:mysql://localhost:3306/db_demo
DB_USERNAME=DB_USERNAME
DB_PASSWORD=DB_PASSWORD

```

### 3. Build and Run the Application

Run the application using Maven:

```bash
mvn spring-boot:run

```

Alternatively, open the project in **IntelliJ IDEA**, allow Maven to resolve dependencies, and run the main application class (`SpringBootSecurityDemoApplication`).

### 4. Access the Application

Open your browser and navigate to:

```text
http://localhost:8080/login

```

Authenticate at the login page using the credentials configured via the AdminPassword (ADMIN) or UserPassword (USER) environment variables. Once signed in, USER accounts can view their profile details,
while ADMIN accounts gain full access to the user management dashboard to create, edit, and remove users.