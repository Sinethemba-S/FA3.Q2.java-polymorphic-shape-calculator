# Java Polymorphic Shape Application
### Tech Stack: Java SE (NetBeans IDE)

## Project Overview
A geometry calculation tool for `Circle` and `Cylinder` objects developed during my 1st year at Boston City Campus. This project demonstrates polymorphism, custom exception handling, and dynamic collection storage.

## Key Features
* **Formatted Input Parsing:** Parses structured user strings (e.g., `CIRCLE:5.0` or `CYLINDER:4.0, 10.0`) using `split()`, `trim()`, and wrapper class parsing (`Double.parseDouble()`).
* **Custom Validation:** Throws and catches a custom `InvalidDimensionException` for negative or non-numeric inputs, ensuring clean execution via `finally` blocks.
* **Polymorphic Storage:** Stores mixed `Circle` and `Cylinder` instances inside a single `ArrayList<Circle>` and renders outputs via overridden `toString()` methods.

## Java Concepts Demonstrated
* **Polymorphism & Overriding:** `Cylinder` extends `Circle`, overriding `calculateArea()` for surface area and `toString()` for formatted reporting.
* **Custom Exceptions:** Implements `InvalidDimensionException` extending `Exception` for domain-specific error handling.
* **Generics & Collections:** Uses `ArrayList<Circle>` with enhanced `for-each` loops.
