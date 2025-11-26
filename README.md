Organizer Management API — Spring Boot + MySQL
# Project Description

This project provides backend APIs to:

Register new organizers

Fetch organizer details

Search organizers using name/email/phone

Support pagination and soft delete (optional)

Built using Java 17, Spring Boot, JPA, and MySQL.

#Tech Stack

Java 17+

Spring Boot 3.x

Spring Web

Spring Data JPA

MySQL

Maven

# API Endpoints
1. Create Organizer

POST /api/organizers

Request Body

{
  "name": "ABC Pvt Ltd",
  "email": "abc@gmail.com",
  "phone": "9876543210",
  "businessType": "Retail"
}


Responses

201 CREATED – Success

400 BAD REQUEST – Validation failed

409 CONFLICT – Email or phone already exists

2. Get Organizer by ID

GET /api/organizers/{id}

Response

{
  "id": 1,
  "organizerCode": "ORG00001",
  "name": "ABC Pvt Ltd",
  "email": "abc@gmail.com",
  "phone": "9876543210",
  "businessType": "Retail",
  "status": "ACTIVE"
}

2. Search Organizers

GET /api/organizers/search?q=abc&page=0&size=5

Response

[
  {
    "id": 1,
    "name": "ABC Pvt Ltd",
    "email": "abc@gmail.com"
  }
]

 MySQL Configuration

Add the following in application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/organizerdb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
