Further Object-Oriented Programming (Java)

This repository contains my full set of lab exercises and coursework from the Further Object-Oriented Programming module.
The project was originally developed in IntelliJ during my degree. After graduation, I no longer had access to my university Git server, so I restored the project from my local files and uploaded it here. All source code is intact, although the original commit history is not available.

The labs cover a range of Java fundamentals, OOP concepts, and applied programming tasks.
Each package focuses on a specific theme, with both main code and corresponding unit-style tests.

Project Structure
src/
  docs/
    Assignment2Report.pdf
  main/
    java/
      blocks/
      geometry/
      graphics/
      hello/
      javapy/
      lists/
      metrics/
      reflection/
      shapes/
      stats/
  test/
    java/
      blocks/
      geometry/
      hello/
      lists/
      metrics/
      reflection/
      shapes/
      stats/


Below is a short description of what each package contains.

Package Descriptions
blocks: Basic Algorithms & Control Flow

Contains small standalone classes implementing introductory algorithmic problems:

Counting, max values, Fibonacci generation

First non-repeating character

String reversal

Working with multiples
Each file typically has a companion Main class demonstrating program execution.

geometry: Shape Modelling & Calculations

Implements 2D and 3D geometric objects:

Circle, Rectangle, Square, Triangle

Cube, Cuboid, Cylinder, Sphere
These classes include constructors, fields, getters and logic for computing areas, perimeters or volumes.

graphics: Simple Drawing / Visual Representation

Contains small graphical demos (House, Tree) used to practise composition, object modelling and basic drawing logic.

hello: Introductory Java Programs

Simple starter classes:

Basic print statements

Personalised messages

Console output fundamentals

javapy: Java & Python Style Exercise

Includes a small integration or style-focused exercise (JavaPythonIntegration.java) used for mixed-language concepts during the module.

lists: Collections & Generics

Exercises working with Java lists:

Reversing lists

Removing duplicates

Merging lists

Calculating statistics from list contents
Introduces iteration, generics and collection operations.

metrics: Unit Conversions

Small programs converting:

Temperatures

Distances
Focuses on method design, constants and clean data transformations.

reflection: Exploring Java Reflection

Implements utilities to:

Inspect classes

List methods

Demonstrate runtime type discovery
These labs introduce more advanced Java features.

shapes: Abstract Classes & Interfaces

A more OOP-focused modelling package:

Shape abstract class

Drawable interface

A factory (ShapeFactory)

A calculator (ShapeAreaCalculator)
Demonstrates polymorphism, abstraction and clean separation of interfaces vs implementations.

stats: Statistics & Data Processing

Implements:

Average calculations

Frequency counting

Histogram generation
Exercises combining loops, collections and basic data analysis.

Tests (src/test/java)

The test tree mirrors the structure of src/main/java.
These tests were used during the module to verify that each lab functioned correctly and to support iterative debugging.

How to Run the Project
Using IntelliJ IDEA

Open IntelliJ

Select File → Open… and choose the root folder

Let IntelliJ index the project

Navigate to any class containing a main method

Click the green Run icon

Using VS Code

Install the Java Extension Pack

Open the project folder in VS Code

Let it auto-detect and build the Java project

Open a class with a main method

Click Run

Purpose of This Repository

This project serves as a record of my core Java/OOP training.
It demonstrates:

Strong foundations in object-oriented programming

Clean class design and modular code

Understanding of inheritance, interfaces and abstraction

Experience with collections, algorithms and reflection

Ability to write and maintain structured Java applications

I continue to use this repository as a reference point while progressing into more advanced software engineering.
