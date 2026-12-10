# Java App Migration: Part 6 - Spring Annotation Configuration APP

Author: Mahdi Aouchiche (https://github.com/mahdi-aouchiche/Java-App-Migration-6_Spring-Annotation-Configuration-APP)

## Overview

This Java App Migration Part 6 showcases the migration of the previous application, which uses Spring IoC with XML-based configuration, to a Spring application configured entirely through Java-based annotations.

The application continues to use Hibernate as an Object-Relational Mapping (ORM) framework while replacing XML bean definitions with annotation-driven configuration and dependency injection.

The Java Web Application remains an employee management system used to manage employees and departments within a company.

## Major Advantages

* Reduces configuration complexity by replacing XML bean definitions with Java-based annotations such as `@Configuration`, `@Bean`, `@Repository`, and `@Service`.
* Improves maintainability by keeping configuration closer to the source code.
* Reduces coupling through Dependency Injection (DI), allowing Spring to manage object creation and dependencies.
* Improves testability by making it easier to provide and mock dependencies during testing.
* Centralizes application configuration within dedicated configuration classes, making updates and changes easier to manage.

Note: Login info to run the app: username = Admin, password = 123

---

### Migration Series Roadmap
* **Part 1:** [JDBC APP](https://github.com/mahdi-aouchiche/Java-App-Migration-1_JDBC-APP) (Console / JDBC)
* **Part 2:** [Servlet APP](https://github.com/mahdi-aouchiche/Java-App-Migration-2_Servlet-APP) (Java Servlets)
* **Part 3:** [JSP APP](https://github.com/mahdi-aouchiche/Java-App-Migration-3_JSP-APP) (JavaServer Pages)
* **Part 4:** [Hibernate APP](https://github.com/mahdi-aouchiche/Java-App-Migration-4_HIBERNATE-APP) (Hibernate ORM)
* **Part 5:** [Spring XML Configuration APP](https://github.com/mahdi-aouchiche/Java-App-Migration-5_Spring-XML-Configuration-APP) (Spring IoC XML)
* **Part 6:** [Spring Annotation Configuration APP](https://github.com/mahdi-aouchiche/Java-App-Migration-6_Spring-Annotation-Configuration-APP) (Spring Annotations)
* **Part 7:** [Spring MVC APP](https://github.com/mahdi-aouchiche/Java-App-Migration-7_Spring-MVC-APP) (Spring MVC)
* **Part 8:** [Spring Boot Security with OAuth 2.0 APP](https://github.com/mahdi-aouchiche/Java-App-Migration-8_Spring-Boot-Security-with-OAuth-2.0) (Spring Boot 3 / OAuth 2.0)

---

### Java App Migration Series (Complete Roadmap)

Follow the step-by-step evolution of this Employee Management System from a standalone console application to a modern, OAuth 2.0-secured Spring Boot application:

| Part | Repository | Core Architecture & Tech Stack |
|:---|:---|:---|
| **Part 1** | [JDBC APP](https://github.com/mahdi-aouchiche/Java-App-Migration-1_JDBC-APP) | Console application using Core Java, raw JDBC, SQL, and MySQL. |
| **Part 2** | [Servlet APP](https://github.com/mahdi-aouchiche/Java-App-Migration-2_Servlet-APP) | Web application introducing a browser UI with Java Servlets and JDBC. |
| **Part 3** | [JSP APP](https://github.com/mahdi-aouchiche/Java-App-Migration-3_JSP-APP) | Separating presentation views from Servlet controllers using JavaServer Pages (JSP). |
| **Part 4** | [Hibernate APP](https://github.com/mahdi-aouchiche/Java-App-Migration-4_HIBERNATE-APP) | Replacing raw SQL with Hibernate ORM, HQL, many-to-many mapping, and 2nd-level caching. |
| **Part 5** | [Spring XML Configuration APP](https://github.com/mahdi-aouchiche/Java-App-Migration-5_Spring-XML-Configuration-APP)** | **Introducing Spring IoC and Dependency Injection via XML configuration (`applicationContext.xml`). |
| **Part 6** | **[Spring Annotation Configuration APP](https://github.com/mahdi-aouchiche/Java-App-Migration-6_Spring-Annotation-Configuration-APP)** | **Migrating Spring IoC from XML to Java annotations (`@Configuration`, `@Bean`, `@Service`, `@Repository`).** |
| **Part 7** | [Spring MVC APP](https://github.com/mahdi-aouchiche/Java-App-Migration-7_Spring-MVC-APP) | Refactoring Servlets into `@Controller` classes with `DispatcherServlet`, JSTL, and Expression Language (EL). |
| **Part 8** | [Spring Boot Security with OAuth 2.0 APP](https://github.com/mahdi-aouchiche/Java-App-Migration-8_Spring-Boot-Security-with-OAuth-2.0) | Migrating to Spring Boot 3 with embedded Tomcat, JPA `EntityManager`, and Spring Security OAuth 2.0 (GitHub, Facebook, Google). |