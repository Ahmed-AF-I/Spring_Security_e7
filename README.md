# Method-Level Security & Argon2 Demo

A training project focused on exploring advanced authentication and authorization concepts in Spring Security, with particular emphasis on Method-Level Security, Argon2 password hashing, and request rate limiting.

## Overview

This project was built as a learning exercise to gain a deeper understanding of how security mechanisms work beyond basic endpoint protection.

The application demonstrates:

* Password hashing using Argon2
* Endpoint Security with Spring Security
* Method-Level Security using annotations
* Aspect-Oriented Programming (AOP) concepts behind security interception
* Rate Limiting using a custom filter
* Role-based and authority-based access control

## Features

### Authentication

* User authentication with Spring Security
* Secure password storage using Argon2

### Authorization

* Endpoint-level authorization using HTTP security configuration
* Method-level authorization using:

    * `@PreAuthorize`
    * `@PostAuthorize`
    * `@Secured`
    * `@RolesAllowed`

### Rate Limiting

* Request throttling through a custom servlet filter
* Protection against excessive requests and brute-force attacks

## What I Learned

### Argon2 Password Hashing

During this project I explored:

* Why Argon2 is considered one of the strongest password hashing algorithms
* The differences between Argon2 and older approaches such as BCrypt and PBKDF2
* Memory-hard hashing and its resistance against GPU-based attacks
* Configuring Argon2 parameters for security and performance

### Endpoint Security vs Method-Level Security

One of the most important concepts I learned was the distinction between:

#### Endpoint Security

Authorization rules are applied at the HTTP request level.

Example:

```java
http.authorizeHttpRequests(auth ->
    auth.requestMatchers("/admin/**").hasRole("ADMIN")
);
```

Advantages:

* Centralized configuration
* Easy to understand
* Suitable for simple applications

#### Method-Level Security

Authorization rules are applied directly to service methods.

Example:

```java
@PreAuthorize("hasRole('ADMIN')")
public void deleteUser(Long id) {
    ...
}
```

Advantages:

* Fine-grained authorization
* Security remains enforced even if methods are called from different entry points
* Business rules stay close to business logic

## Technical Challenges

### 1. Understanding Argon2

The biggest challenge was understanding:

* Why memory usage is a security feature
* How Argon2 parameters affect performance
* Choosing realistic values for development and production environments

### 2. Understanding Method-Level Security Internals

Another challenge was understanding how Spring Security secures methods internally.

Key topics explored:

* AOP (Aspect-Oriented Programming)
* Dynamic Proxies
* Method Interceptors
* Security Context propagation

I learned that annotations such as `@PreAuthorize` are not executed magically; Spring creates proxies around beans and intercepts method calls before the target method executes.

### 3. Endpoint Security vs Method Security

Understanding when to use each approach required experimentation.

Main conclusion:

* Endpoint Security protects routes.
* Method-Level Security protects business operations.
* Both can be used together for defense in depth.

### 4. Building a Rate Limiting Filter

Implementing a custom rate-limiting filter introduced challenges such as:

* Tracking requests per client
* Choosing expiration strategies
* Returning appropriate HTTP responses
* Integrating the filter into Spring Security's filter chain

## Technologies

* Java
* Spring Boot
* Spring Security
* Argon2
* Maven
* REST APIs

## Future Improvements

* JWT Authentication
* OAuth2 Resource Server
* Keycloak Integration
* Redis-based distributed rate limiting
* Audit logging
* Multi-factor authentication (MFA)

## Conclusion

This project provided hands-on experience with modern application security practices. Beyond simply configuring Spring Security, it helped me understand the underlying mechanisms behind authorization, AOP-based method interception, password hashing strategies, and request rate limiting.
