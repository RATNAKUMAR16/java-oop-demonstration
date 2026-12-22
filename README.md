# Java OOP Demonstration

A compact Java example of abstraction, inheritance, polymorphism, and encapsulation.

## Objective
Demonstrate core object-oriented concepts through a small shape hierarchy.

## Technologies Used
Java 17+ standard library.

## Requirements
JDK 17+.

## Working Principle
An abstract shape contract is implemented by concrete shapes; callers use the shared type while runtime dispatch selects the correct area method.

## Implementation
`src/Shapes.java` contains the hierarchy and demo; `tests/SmokeTest.java` checks calculations and validation.

## Execution Instructions
`javac -d out src/*.java tests/SmokeTest.java && java -ea -cp out SmokeTest`; demo: `java -cp out Shapes`.

## Circuit Diagram
Not applicable: software demonstration.

## Results and Output
Areas are calculated from example dimensions in code, not measured physical values.

## Applications
Java OOP practice and interface-based design.

## Future Improvements
Add interfaces, composition examples, and unit-test framework coverage.
