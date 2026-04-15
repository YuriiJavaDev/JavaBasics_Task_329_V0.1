## Abstract classes and methods: syntax, examples.

### 1. Abstract Class Syntax

Let's look at what an **abstract class** is in Java and why we need one. Imagine you have a LEGO set: you have a set of pieces (e.g., "wheels" or "cubes"), and then there are specific pieces for specific models. An abstract class is like a general instruction manual for handling the pieces without describing how to assemble a specific model: the bricks fit together with grooves, the wheels attach to axles, and the pieces can be built up layer by layer. An abstract class describes these general rules and required steps, but it doesn't describe how to assemble a specific model. Concrete models are subclasses: they take the general instructions and add the missing steps.

In Java, an abstract class is a class that can't be created directly (you can't do **new AbstractClass()**), but you can inherit from it and implement its "unfinished" methods.

Abstract classes are needed when:

- A group of objects share common behavior or state, but some of their logic is different.
- You want to implement some functionality by default, while leaving others to be implemented by descendants.
- You want to prevent direct creation of objects of this class (for example, "Animal" itself is not used, but "Cat" is).

#### How to declare an abstract class

It's simple: before the word **class**, we write the keyword **abstract**.

```java
public abstract class Animal {
    // Fields (e.g., animal name)
    protected String name;
    
    // Constructor
    public Animal(String name) {
        this.name = name;
    }
    
    // Abstract method — just a declaration, no implementation!
    public abstract void makeSound();
    
    // Regular (implemented) method
    public void sleep() {
        System.out.println(name + " sleeps: Zzz...");
    }
}
```

**Characteristics:**

- An abstract class can contain both implemented and abstract methods.
- An abstract class can contain fields, constructors, and even **static** methods.
- You cannot create an object of an abstract class directly:
- `Animal a = new Animal("Someone"); // Error!`

#### How to Declare an Abstract Method

An abstract method is a method without a body, meaning it has no curly braces or code inside. It is declared with the **abstract** keyword and must end with a semicolon.

```java
public abstract void makeSound();
```

- Abstract methods can only be declared within an abstract class.
- A class that inherits an abstract class must implement all abstract methods, otherwise it too becomes **abstract**.

### 2. Inheriting Abstract Classes: How It Works

Let's look at a concrete example. Let's say we have an abstract class **Animal** with an abstract method **makeSound()**. Now let's create a subclass **Dog** that implements this method:

```java
public class Dog extends Animal {
    public Dog(String name) {
        super(name); // Call the base class constructor
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + "barks: Woof-Woof!");
    }
}
```

And another subclass:

```java
public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + "meows: Meow!");
    }
}
```

Now we can use these classes in the program:

```java
public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog("Sharik");
        Animal cat = new Cat("Murka");
        
        dog.makeSound(); // Sharik barks: Woof-Woof!
        cat.makeSound(); // Murka meows: Meow!
        
        dog.sleep(); // Sharik sleeps: Zzz...
        cat.sleep(); // Murka sleeps: Zzz...
    }
}
```

**Note:**

We can declare variables of type **Animal**, but only create objects of concrete (not abstract) descendants.

#### Diagram: what it looks like

```
             Animal (abstract)
                /        \
              Dog        Cat
(implements makeSound) (implements makeSound)
```

### 3. When to use an abstract class versus an interface?

This is one of the most popular interview questions, and for good reason! Let's break it down:

- **Abstract class** — when objects share state (e.g., fields), common logic (methods with implementations), and you want to provide a "skeleton" of behavior with the ability to customize it.
- **Interface** — when you only want to define a set of methods (a contract), without implementation or state. With Java 8, interfaces have received **default/static** methods, but an interface still describes "what an object should be able to do," not "how it does it."

**Real-life example:**

"Bird" is an abstract class: all birds have a beak, wings, and can fly (but in different ways).

"Flying" interface: not only birds can fly, but also airplanes and superheroes! Everyone flies differently, but the main thing is that they can.

### 4. Practical Examples

#### Example 1: Abstract class with partial implementation

Let's say you're making a game with different types of transport. They can all move, but they do so differently. But they all have a speed, a name, and a standard way to stop.

```java
public abstract class Transport {
    protected String name;
    protected int speed;
    
    public Transport(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }
    
    // Abstract method — implementation in descendants
    public abstract void move();
    
    // Implemented method
    public void stop() {
        System.out.println(name + " stopped.");
    }
}

public class Car extends Transport {
    public Car(String name, int speed) {
        super(name, speed);
    }
    
    @Override
    public void move() {
        System.out.println(name + " travels along the road at a speed of " + speed + " km/h.");
    }
}

public class Bicycle extends Transport {
    public Bicycle(String name, int speed) {
        super(name, speed);
    }
    
    @Override
    public void move() {
        System.out.println(name + " pedals at a speed of " + speed + " km/h.");
    }
}
```

Usage:

```java
    Transport car = new Car("Toyota", 120);
    Transport bike = new Bicycle("Stels", 25);
    
    car.move(); // The Toyota travels along the road at a speed of 120 km/h.
    bike.move(); // The Stels pedals at a speed of 25 km/h.
    
    car.stop(); // The Toyota has stopped. bike.stop(); // Stels has stopped.
```

#### Example 2: Abstract method with parameter

```java
public abstract class Shape { 
    public abstract double area();
}

public class Circle extends Shape { 
    private double radius; 
    
    public Circle(double radius) { 
        this.radius = radius; 
    } 
    @Override 
    public double area() { 
        return Math.PI * radius * radius; 
    }
}

public class Rectangle extends Shape { 
    private double width, height; 
    public Rectangle(double width, double height) { 
        this.width = width; 
        this.height = height; 
    } 
    @Override 
    public double area() { 
        return width * height; 
    }
}
```

Usage:

```java
    Shape c = new Circle(3);
    Shape r = new Rectangle(4, 5);
    
    System.out.println("Area of ​​a circle: " + c.area());
    System.out.println("Area of ​​a rectangle: " + r.area());
```

### 5. Features and nuances of abstract classes

- An abstract class can contain any access modifiers: **public, **protected, **private** (for example, for fields).
- You can declare an abstract class without abstract methods. This is useful if you simply want to prevent the creation of instances of the base class.
- If a class inherits an abstract class but does not implement all abstract methods, it must also be declared as **abstract**.
- An abstract class can have constructors. They are called when the derived object is created (via **super**(...)).
- Abstract methods cannot be **private** (otherwise, they cannot be implemented in the derived class).
- Abstract classes can contain **static** methods and fields.
- An abstract class can implement interfaces, but is not required to implement their methods—subclasses can.

#### Table: Comparison of abstract classes and interfaces

| | **Abstract class** | **Interface** |
| --- | --- | --- |
| Keyword | `abstract class` | `interface` |
| Can contain fields | Yes (any) | Since Java 8 — only **static/final** |
| Methods with implementation | Yes | Since Java 8 — **default/static** |
| Abstract methods | Yes | Yes |
| Multiple inheritance | No | Yes (can implement multiple interfaces) |
| Constructors | Yes | No |
| Can create an object | No | No |

### 6. Common Mistakes When Working with Abstract Classes and Methods

**Mistake №1: Trying to create an instance of an abstract class.**

If you write **new Animal("Someone")**, the compiler will immediately remind you that abstract classes aren't designed for this. Remember: abstraction is a "skeleton," not a "living organism."

**Mistake №2: Forgetting to implement all abstract methods in a subclass.**

If your class doesn't implement at least one abstract method of the base class, it must itself be declared as **abstract**, otherwise you'll get a compiler error.

**Mistake №3: Declaring an abstract method outside an abstract class.**

In Java, you can't declare an abstract method in a regular (non-abstract) class—the compiler will immediately complain.

**Mistake №4: Trying to make an abstract method private or static.**

Abstract methods cannot be private (otherwise they can't be overridden) and they cannot be static (because static methods cannot be overridden). They also cannot be final because final prohibits overriding.

**Mistake №5: Forgetting the access modifier on an abstract method.**

If you don't explicitly specify the modifier, the method will have package-private visibility, which is sometimes not what you want.
