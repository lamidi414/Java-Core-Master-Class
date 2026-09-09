package day08_Inheritance_Polymorphism;

// Parent class (superclass)
class Animal {
    // Fields
    protected String name;
    protected int age;
    
    // Constructor
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Method
    public void eat() {
        System.out.println(name + " is eating.");
    }
    
    // Method that will be overridden
    public void makeSound() {
        System.out.println(name + " makes a generic animal sound.");
    }
    
    // Getter
    public String getName() {
        return name;
    }
}

// Child class (subclass) that inherits from Animal
class Dog extends Animal {
    // Additional field specific to Dog
    private String breed;
    
    // Constructor
    public Dog(String name, int age, String breed) {
        // Call parent constructor
        super(name, age);
        this.breed = breed;
    }
    
    // Method overriding
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
    
    // Additional method specific to Dog
    public void fetch() {
        System.out.println(name + " fetches the ball!");
    }
    
    // Getter for breed
    public String getBreed() {
        return breed;
    }
}

// Another child class that inherits from Animal
class Cat extends Animal {
    // Additional field specific to Cat
    private String color;
    
    // Constructor
    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }
    
    // Method overriding
    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }
    
    // Additional method specific to Cat
    public void climb() {
        System.out.println(name + " climbs the tree!");
    }
    
    // Getter for color
    public String getColor() {
        return color;
    }
}

public class InheritanceExample {

    public static void main(String[] args) {
        System.out.println("=== Inheritance in Java ===\n");
        
        // Creating objects
        Animal genericAnimal = new Animal("Generic Animal", 5);
        Dog myDog = new Dog("Buddy", 3, "Golden Retriever");
        Cat myCat = new Cat("Whiskers", 2, "Gray");
        
        // Accessing parent class members
        System.out.println("--- Parent Class Members ---");
        System.out.println("Generic Animal name: " + genericAnimal.getName());
        genericAnimal.eat();
        genericAnimal.makeSound();
        
        System.out.println("\n--- Dog Class (Child of Animal) ---");
        System.out.println("Dog name: " + myDog.getName());
        System.out.println("Dog breed: " + myDog.getBreed());
        myDog.eat();           // Inherited from Animal
        myDog.makeSound();     // Overridden in Dog
        myDog.fetch();         // Specific to Dog
        
        System.out.println("\n--- Cat Class (Child of Animal) ---");
        System.out.println("Cat name: " + myCat.getName());
        System.out.println("Cat color: " + myCat.getColor());
        myCat.eat();           // Inherited from Animal
        myCat.makeSound();     // Overridden in Cat
        myCat.climb();         // Specific to Cat
        
        // Demonstrating polymorphism - treating child objects as parent type
        System.out.println("\n--- Polymorphism: Treating Child Objects as Parent Type ---");
        Animal pet1 = new Dog("Max", 4, "Labrador");
        Animal pet2 = new Cat("Luna", 1, "White");
        
        pet1.eat();     // From Animal
        pet1.makeSound(); // Dog's version (polymorphism)
        
        pet2.eat();     // From Animal
        pet2.makeSound(); // Cat's version (polymorphism)
    }
}