// Day 08 - Inheritance in JavaScript (for comparison with Java)

// Parent class (base class)
class Animal {
    // Constructor
    constructor(name, age) {
        this.name = name;
        this.age = age;
    }
    
    // Method
    eat() {
        console.log(`${this.name} is eating.`);
    }
    
    // Method that can be overridden
    makeSound() {
        console.log(`${this.name} makes a generic animal sound.`);
    }
    
    // Getter
    getName() {
        return this.name;
    }
}

// Child class (derived class) that inherits from Animal
class Dog extends Animal {
    // Constructor
    constructor(name, age, breed) {
        // Call parent constructor
        super(name, age);
        this.breed = breed;
    }
    
    // Method overriding
    makeSound() {
        console.log(`${this.name} barks: Woof! Woof!`);
    }
    
    // Additional method specific to Dog
    fetch() {
        console.log(`${this.name} fetches the ball!`);
    }
    
    // Getter for breed
    getBreed() {
        return this.breed;
    }
}

// Another child class that inherits from Animal
class Cat extends Animal {
    // Constructor
    constructor(name, age, color) {
        super(name, age);
        this.color = color;
    }
    
    // Method overriding
    makeSound() {
        console.log(`${this.name} meows: Meow! Meow!`);
    }
    
    // Additional method specific to Cat
    climb() {
        console.log(`${this.name} climbs the tree!`);
    }
    
    // Getter for color
    getColor() {
        return this.color;
    }
}

// Example usage
console.log("=== Inheritance in JavaScript ===\n");

const animal = new Animal("Generic Animal", 5);
const dog = new Dog("Buddy", 3, "Golden Retriever");
const cat = new Cat("Whiskers", 2, "Gray");

console.log("--- Parent Class Members ---");
console.log(`Animal name: ${animal.getName()}`);
animal.eat();
animal.makeSound();

console.log("\n--- Dog Class (Child of Animal) ---");
console.log(`Dog name: ${dog.getName()}`);
console.log(`Dog breed: ${dog.getBreed()}`);
dog.eat();           // Inherited from Animal
dog.makeSound();     // Overridden in Dog
dog.fetch();         // Specific to Dog

console.log("\n--- Cat Class (Child of Animal) ---");
console.log(`Cat name: ${cat.getName()}`);
console.log(`Cat color: ${cat.getColor()}`);
cat.eat();           // Inherited from Animal
cat.makeSound();     // Overridden in Cat
cat.climb();         // Specific to Cat

// Demonstrating polymorphism - treating child objects as parent type
console.log("\n--- Polymorphism: Treating Child Objects as Parent Type ---");
const pets = [dog, cat]; // Both Dog and Cat inherit from Animal

pets.forEach(pet => {
    pet.eat();           // From Animal
    pet.makeSound();     // Child's version (polymorphism)
});