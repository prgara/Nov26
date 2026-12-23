== ----> compare memory addresses. Are they literally the same object.
.equals()  ----> Compare actual content. do they contain the same characters.


StringBuilder -- mutable object, not thread safe, non-synchronised, faster
StringBuffer -- mutable object, thread safe, synchronised, slower

=====================================================================
OOPs Pillars

- Inheritance ---> It is a mechanism where one class can inherit the methods and fields from the parent class which promotes code reusability.
- Encapsulation ---> bundling the data and methods in a single unit.
- Abstraction ----> hiding unnecessary details and show only necessary feature.
- Polymorphism  ----> Ability of an object to behave differently based on context.



DOG,Cat, Bird --- name, age and eat()

We can inherit the properties, behaviour using extends keyword.
Put all the common properties and beaviour in a parent class.

Super/parent --- the class being inherited from
Child/subclass ---- class that inherits

Use inheritance when there is IS A relationship between the classes.

DRY --- Don't repeat yourself

WAP to create vehicle class(brand, speed, accelerate()). CAR & Motorcycle add one unique feature
Create one object of each and call the inherited & unique methods.

Type of inheritance

- Single -- one parent and one child class
- Multilevel -- A chain
- Hierarchical -- one parent & multiple child
- Multiple -- one child, multiple parents


**Topic for PPT**

- JVM
- Garbage collection
- SOLID principles
- Serialization/desrialization

