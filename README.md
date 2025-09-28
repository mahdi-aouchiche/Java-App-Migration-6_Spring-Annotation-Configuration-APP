# Java App Migration: Part 6 - Spring Annotation Configuration APP

Author: Mahdi Aouchiche (<https://github.com/mahdi-aouchiche/Java-App-Migration-6_Spring-Annotation-Configuration-APP>)

## Overview

This Java App Migration Part 6 show cases the migration of a java app configured only in xml, which implements Hibernate using an Object-Relational Mapping (ORM) approach, to a Spring app using Inversion of Control (IoC) Container with only Java Annotations based configuration. 

The Java Web Application is an example to manage employees in a company with different department.

## Major Advantages

* Reduce the complexity of the configuration by using Java Stereotype Annotations (@Configuration, @Bean, @Repository, @Service, ...)
* Reduce coupling through DI which provides dependencies at compile time
* Improve testability by easily providing the dependency we want to test.
* Centralize the configuration in a 'config' class file which makes updates or changes easy in one place. 

Note: Login info to run the app: username = Admin, password = 123

