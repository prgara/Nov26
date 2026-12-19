2-Dimensional array

An array of arrays, array inside an array.

[2][3] [r][c]

seats.length ---- give you the rows
seats[0].length --- gives you the columns.


WAP to create a 2d array 3X5 and then print the sum of all ele.
WAP to find and print the empty seats.
{1,0,1},
{1,1,0},
{0,0,1}

0 -- empty seat
1 -- seat booked

r1c2 is empty
r2c3 is empty
r3c1 is empty
r3c2 is empty


{85,95,78} stu1
{82,99,79} stu2

find total marks of stu1 and stu2

this --- it is a keyword which refers to the current object


static ---- this belongs to the class not to the individual object.
It is created once when class is loaded and shared across all objects of the class.
Always access static using class name not object name.
static loaded into memory before any obj is created.

Stack & heap 
stack --- local var
heap --- objects
method area ---- static

Static var ---
static methods -- it cannot access instance var directly.
static block
static class --- 


Modifiers
Access --- 
non-access --- static


https://www.freecodecamp.org/news/jvm-tutorial-java-virtual-machine-architecture-explained-for-beginners/



String ---> It is sequence of characters. non-primitive. it is a class
2 ways to create a string
- literal
- using new keyword

String are Immutable. Once created, its value cannot be changed. 

String constant Pool --- SCP --- It is an area in heap and string literal are stored here.

Using string literal, 1 object is created in SCP.
Using new keyword, 1 obj created in SCP if not there and 1 obj created in heap.

if you try to chnage/modify/amend the string, it will create a new entry in memory and points to that location.

== vs equals


try different string methods

**WAP for below:**

- Reverse a string
- Palindrome ---- madam
- count vowels