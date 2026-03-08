# Grocery Store API Automation Framework

This project is a **Rest Assured + Cucumber + TestNG** based API automation framework developed for the **Grocery Store API**. It follows a clean and scalable **POM-style architecture for APIs** using a dedicated service layer for endpoint handling, reusable utilities, and Cucumber feature files for readable BDD scenarios.

## Tech Stack

- **Java**
- **Rest Assured**
- **Cucumber (Gherkin)**
- **TestNG**
- **Maven**
- **Eclipse**

## Framework Highlights

- BDD-style API automation using **Cucumber feature files**
- Reusable API service classes for each module
- Centralized configuration management
- Shared scenario context for dynamic data handling
- Clean separation of:
  - Feature files
  - Step definitions
  - API classes
  - Utility classes
  - Runner classes

## Covered API Modules

This framework automates the following Grocery Store API endpoints:

- **Status API**
  - Verify API availability

- **Products API**
  - Get all products
  - Get single product

- **Cart API**
  - Create cart
  - Get cart
  - Get cart items
  - Add item to cart
  - Update item quantity
  - Replace product in cart
  - Delete item from cart

- **API Client Registration**
  - Register API client
  - Generate access token

- **Orders API**
  - Create order
  - Get all orders
  - Get single order
  - Update order
  - Delete order

## Project Structure

```text
GroceryStoreApiAutomation
├── src/test/java
│   ├── api
│   │   ├── BaseApi.java
│   │   ├── StatusApi.java
│   │   ├── ProductApi.java
│   │   ├── CartApi.java
│   │   ├── ClientApi.java
│   │   └── OrderApi.java
│   ├── context
│   │   └── ScenarioContext.java
│   ├── runners
│   │   └── TestRunner.java
│   ├── stepdefinitions
│   │   └── GrocerySteps.java
│   └── utils
│       └── ConfigReader.java
├── src/test/resources
│   ├── features
│   │   └── groceryStore.feature
│   └── config.properties
├── testng.xml
└── pom.xml