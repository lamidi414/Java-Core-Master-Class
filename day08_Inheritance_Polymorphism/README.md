# Day 08 - Inheritance & Polymorphism

## Explanation

### Inheritance
**Inheritance** is a mechanism where a new class (subclass/child) is derived from an existing class (superclass/parent). The child inherits fields and methods from the parent, promoting code reuse.

- **`extends` keyword**: Used to inherit from a parent class.
- **`super` keyword**: Used to call parent class constructor or methods.
- **Method overriding**: Subclass provides a specific implementation of a method already defined in the parent.
- **Access modifiers**: `public`, `protected`, `private` control inheritance visibility.

### Polymorphism
**Polymorphism** means "many forms." It allows objects to be treated as instances of their parent class. The same method call can behave differently based on the actual object type.

- **Runtime polymorphism (method overriding)**: The JVM determines which method to call at runtime based on the actual object type.
- **Compile-time polymorphism (method overloading)**: Multiple methods with the same name but different parameters in the same class.
- **Upcasting**: Treating a child object as a parent type.
- **Abstract classes and interfaces**: Define contracts that subclasses must implement.

### Sample Code:
- `examples/InheritanceExample.java` - Demonstrates parent-child class relationships and method overriding.
- `examples/PolymorphismExample.java` - Demonstrates runtime and compile-time polymorphism with shapes and calculator overloading.

## Files
- `examples/InheritanceExample.java` - Learning example for inheritance
- `examples/PolymorphismExample.java` - Learning example for polymorphism
- `tasks/InheritanceTask.java` - Practice tasks
- `tasks/PolymorphismTask.java` - Practice tasks
- `solutions/InheritancePolymorphismSolutions.java` - Fully working solutions
