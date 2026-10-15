# Contact Management System

A Java-based web application for managing contacts using Java Servlets, JDBC, PostgreSQL, HTML, and Apache Tomcat.

## Features

- Add new contacts
- View and load saved contacts
- Update existing contact details
- Delete contacts
- Store contact data in a PostgreSQL database

## Technologies Used

- **Backend:** Java, Java Servlets, JDBC
- **Frontend:** HTML
- **Database:** PostgreSQL
- **Server:** Apache Tomcat
- **JDBC Driver:** PostgreSQL JDBC Driver

## Project Structure

```text
Contact-Management-System/
├── src/
│   ├── AddContactServlet.java
│   ├── DBConnection.java
│   ├── DeleteContactServlet.java
│   ├── LoadContactsServlet.java
│   └── UpdateContactServlet.java
├── webapp/
│   ├── index.html
│   ├── add.html
│   ├── update.html
│   ├── delete.html
│   └── WEB-INF/
│       ├── web.xml
│       └── classes/
├── lib/
│   └── postgresql-42.7.10.jar
└── sql/
```

## Setup

1. Install a compatible JDK, Apache Tomcat, and PostgreSQL.
2. Create the required PostgreSQL database and contact table.
3. Update the database URL, username, and password in `DBConnection.java`.
4. Configure the PostgreSQL JDBC driver in the application's classpath.
5. Deploy the web application to Tomcat.
6. Start Tomcat and open the application in your browser.

## Note

This repository contains the Java source code, web pages, deployment configuration, compiled classes, and PostgreSQL JDBC driver.

Configure your own database credentials before running the application.
