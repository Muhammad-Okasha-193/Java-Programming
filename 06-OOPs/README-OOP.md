# Java OOP Expanded Pack

## OOP concepts explained in beginner language

1. **Class:** A blueprint that describes what data and actions an object has.
2. **Object:** A real instance created from a class. For example, `new Student()` creates a Student object.
3. **Fields:** Variables declared inside a class. They store an object's information.
4. **Methods:** Functions declared inside a class. They define what an object can do.
5. **Constructor:** A special block that runs when an object is created. It initializes the object.
6. **Encapsulation:** Protect fields by making them `private`, then use public getters and setters to access or validate them.
7. **Inheritance:** A child class uses or extends features of a parent class with `extends`.
8. **Polymorphism:** One parent type can refer to different child objects, and overridden methods behave according to the actual object.
9. **Method overloading:** Same method name but different parameter lists.
10. **Method overriding:** A child class replaces an inherited method with its own implementation.
11. **Abstraction:** Show the important operation while hiding implementation details. Java supports this with abstract classes and interfaces.
12. **Interface:** A contract of methods that a class agrees to implement using `implements`.
13. **this:** Refers to the current object. Often used to distinguish a field from a parameter with the same name.
14. **super:** Refers to the parent-class part of the current object.
15. **static:** Belongs to the class and is shared by all objects, rather than belonging to one object.
16. **final:** Prevents reassignment of a variable, overriding of a method, or inheritance of a class, depending on where it is used.

## Recommended order
Class/Object -> Fields/Methods -> Constructor -> Encapsulation -> Getters/Setters -> this -> Inheritance -> super -> Overloading -> Overriding -> Polymorphism -> Abstract classes -> Interfaces -> static -> final.

## Projects included
- Employee Payroll
- Shape Area Calculator
- Vehicle Rental
- Library Book Manager
- Online Shopping Cart

## How to run a file
Open a terminal in the folder containing the `.java` file, then run:

    javac Encapsulation.java
    java Encapsulation

Run one file at a time. Each example is a separate Java program.
