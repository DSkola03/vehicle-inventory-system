
# Vehicle Inventory Management System

## Project Overview

A Java-based console application designed to manage vehicle inventory through an interactive menu-driven interface. This project demonstrates object-oriented programming, encapsulation, Java collections, searching algorithms, and modular application development.

The application allows users to add vehicles, retrieve inventory information, search by brand, and perform price calculations.

## Features

- Add vehicles with brand, model, year, and price information.
- Display all vehicles in the inventory.
- Perform case-insensitive searches by vehicle brand.
- Calculate the average price of all vehicles.
- Identify and display the most expensive vehicle.
- Handle empty inventory conditions.
- Navigate through an interactive console menu.
- Display prices using formatted currency output.

## Technologies Used

- Java
- Java Collections Framework (ArrayList)
- Object-Oriented Programming (OOP)
- Scanner
- Git and GitHub

## Project Structure

| File | Description |
| --- | --- |
| Vehicle.java | Defines the vehicle object, including private attributes, constructor, getters, setters, and display method. |
| VehicleInventory.java | Manages vehicle objects, inventory operations, searching, calculations, and the interactive menu. |

## Technical Concepts Demonstrated

- Classes and objects
- Encapsulation and access modifiers
- Constructors, getters, and setters
- ArrayList collections
- Object manipulation
- Enhanced for-loops
- Switch statements
- Do-while loops
- Linear searching
- Aggregation and maximum-value algorithms
- Modular programming
- Conditional logic

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or newer recommended
- A terminal or Java-compatible IDE

### Compile the Application

```bash
javac Vehicle.java VehicleInventory.java
```

### Run the Application

```bash
java VehicleInventory
```

## Example Menu

```text
===== Vehicle Inventory =====
1. Add vehicle
2. Display all vehicles
3. Search by brand
4. Calculate average price
5. Display most expensive vehicle
6. Exit

Enter your choice:
```

## Algorithm Efficiency

| Operation | Time Complexity |
| --- | --- |
| Add vehicle | O(1) amortized |
| Display all vehicles | O(n) |
| Search by brand | O(n) |
| Calculate average price | O(n) |
| Find most expensive vehicle | O(n) |

## Current Limitations

- Inventory data is stored in memory and resets when the application closes.
- The application assumes valid numeric input.
- Vehicle updates and removal are not currently supported.

## Future Improvements

- Add vehicle removal and update functionality.
- Implement unique vehicle identification numbers.
- Improve input validation and exception handling.
- Add sorting and filtering capabilities.
- Implement persistent storage using SQL and JDBC.
- Develop automated unit tests using JUnit.
- Build a REST API using Spring Boot.
- Develop a graphical or web-based user interface.

## Project Purpose

This project was developed as part of my independent software engineering practice to strengthen my Java programming, object-oriented design, problem-solving, and application development skills.

The goal is to progressively expand this application from a console-based inventory system into a more comprehensive software solution.
