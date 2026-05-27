# Unit Measurement System

Welcome to the **Unit Measurement System** project! This repository is designed as a hands-on learning tool for beginner to intermediate developers to explore fundamental Java concepts, object-oriented design patterns, and the essentials of unit testing.

### 1. Introduction
The Unit Measurement System is a focused Java application that provides a robust way to represent and manipulate physical measurements (like distance) associated with specific units. Its primary educational value lies in demonstrating how to create **immutable objects**, maintain **type safety** using Enums, and ensure code reliability through **automated unit tests**. By exploring this project, you'll see how to write clean, defensive code that handles basic arithmetic while preventing common errors (like adding meters to centimeters).

### 2. Core Concepts Demonstrated
This project showcases several key Java features that are essential for any professional developer:

*   **Enums for Type Safety**: The `Units` enum ensures that only valid units (like `M`, `CM`, `KM`) can be assigned to a measurement.
    *   *See `Units.java` for the full definition.*
*   **Immutability**: The `Measurement` class is designed as an immutable "Value Object." Notice how methods like `add()` and `subtract()` return *new* instances instead of modifying the existing one.
    *   *See `Measurement.java`'s class definition and methods (lines 15-27).*
*   **Encapsulation**: Fields are marked as `private` and `final`, protecting the internal state of the object.
    *   *See `Measurement.java` (lines 7-8).*
*   **Method Overriding (`equals` and `hashCode`)**: Essential for comparing objects by their value rather than their memory address.
    *   *See `Measurement.java`'s `equals` and `hashCode` methods (lines 29-48).*
*   **Exception Handling**: The code uses "fail-fast" logic by throwing exceptions when invalid operations are attempted.
    *   *See `Measurement.java`'s `add` method (lines 16-18) for an example of `IllegalArgumentException`.*
*   **Unit Testing with JUnit 5**: Demonstrates how to verify logic and test both "happy paths" and error conditions.
    *   *See `MeasurementTest.java` for examples of `assertEquals` and `assertThrows`.*

### 3. Project Structure at a Glance
The project is organized into three main components:

*   **`Units.java`**: A simple enumeration defining the supported units of measurement.
*   **`Measurement.java`**: The core logic class. It stores a `distance` and a `Units` type, and provides methods for addition and subtraction. It interacts with the `Units` enum to ensure consistency.
*   **`MeasurementTest.java`**: The test suite that validates the behavior of the `Measurement` class, ensuring that calculations are correct and that improper operations (like mismatched units) are caught.

### 4. Ideas for Expansion/Learning
Ready to take your skills to the next level? Here are some ideas to practice what you've learned:

1.  **Unit Conversion**: Modify the `add()` method to support adding different units (e.g., adding 100cm to 1m to get 2m). You'll need to add conversion logic to the `Units` enum.
2.  **Multiplication and Division**: Implement methods to scale measurements (e.g., `multiply(int factor)`).
3.  **New Dimensions**: Expand the project to handle different types of measurements, such as Weight (Grams, Kilograms) or Time (Seconds, Minutes).
4.  **Advanced Sorting**: Implement the `Comparable<Measurement>` interface in the `Measurement` class so you can sort a list of measurements by their magnitude.

Happy coding!
