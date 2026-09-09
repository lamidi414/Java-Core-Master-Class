# Day 09 - Encapsulation & Abstraction

## Explanation

### Encapsulation
**Encapsulation** is the bundling of data (fields) and methods that operate on that data into a single unit (class). It restricts direct access to internal data, protecting integrity.

- **Private fields**: Fields are declared `private` to hide implementation details.
- **Public getters and setters**: Controlled access to private fields with validation.
- **Data validation**: Setters can enforce constraints (e.g., age > 0, salary > 0).
- **Information hiding**: Internal representation is hidden from outside the class.

### Abstraction
**Abstraction** focuses on hiding complex implementation details and showing only essential features. It is achieved using abstract classes and interfaces.

- **Abstract classes**: Cannot be instantiated. May contain abstract methods (no body) and concrete methods.
- **Interfaces**: Define a contract of methods that implementing classes must provide.
- **Default methods**: Interfaces can have default implementations.
- **Multiple inheritance of type**: A class can implement multiple interfaces.

### Sample Code:
- `examples/EncapsulationExample.java` - Demonstrates private fields, getters/setters, and validation.
- `examples/AbstractionExample.java` - Demonstrates abstract classes, interfaces, and default methods.

## Files
- `examples/EncapsulationExample.java` - Learning example for encapsulation
- `examples/AbstractionExample.java` - Learning example for abstraction
- `tasks/EncapsulationTask.java` - Practice tasks
- `tasks/AbstractionTask.java` - Practice tasks
- `solutions/EncapsulationSolutions.java` - Fully working solutions
- `solutions/AbstractionSolutions.java` - Fully working solutions
