
/*
=========================================================
              KOTLIN FUNCTIONS - COMPLETE NOTES
=========================================================

TOPICS:
1. Functions
2. Return Values and Expressions
3. Function Overloading
4. Vararg Keyword
5. Default Parameters and Values

=========================================================
1. FUNCTIONS
=========================================================

WHAT IS A FUNCTION?

A function is a block of code that performs a specific task.

We use functions to:
- Reuse code.
- Avoid writing the same code repeatedly.
- Make programs easier to understand.
- Divide a large program into smaller parts.

SYNTAX:

fun functionName() {
    // Code to execute
}

EXAMPLE:
*/

fun greet() {
    println("Hello, Welcome to Kotlin!")
}

// Function with parameters

fun studentDetails(name: String, age: Int) {
    println("Name: $name")
    println("Age: $age")
}

// Function with two parameters

fun multiply(a: Int, b: Int) {
    println("Multiplication: ${a * b}")
}


/*
HOW TO CALL A FUNCTION?

Use the function name followed by parentheses.

Example:
greet()

Parameters vs Arguments:

Parameter:
Variable declared inside the function definition.

Argument:
Actual value passed when calling the function.

Example:
fun add(a: Int, b: Int)

Here, a and b are parameters.

add(10, 20)

Here, 10 and 20 are arguments.


=========================================================
2. FUNCTIONS: RETURN VALUES AND EXPRESSIONS
=========================================================

WHAT IS A RETURN VALUE?

A return value is the result that a function sends
back to the place where it was called.

We use the return keyword to send a value back.

SYNTAX:

fun functionName(): ReturnType {
    return value
}

IMPORTANT:
- return sends a value back.
- Return type specifies the type of value returned.
- A function returning Int must return an Int value.
- A function without a return value normally uses Unit.

EXAMPLE:
*/

fun addNumbers(a: Int, b: Int): Int {
    return a + b
}

fun subtractNumbers(a: Int, b: Int): Int {
    return a - b
}

fun getWelcomeMessage(): String {
    return "Welcome to Kotlin Functions!"
}

// Single-expression function

fun square(number: Int): Int = number * number

// Type inference in single-expression functions

fun cube(number: Int) = number * number * number

// Function returning Boolean

fun isAdult(age: Int): Boolean {
    return age >= 18
}

/*
FUNCTION EXPRESSIONS:

A single-expression function contains one expression
and returns its result automatically.

Example:

fun square(number: Int): Int = number * number

The above function is equivalent to:

fun square(number: Int): Int {
    return number * number
}

IMPORTANT:
When using = for a single-expression function,
you don't need to write return.


=========================================================
3. FUNCTION OVERLOADING
=========================================================

WHAT IS FUNCTION OVERLOADING?

Function overloading means creating multiple functions
with the same name but different parameter lists.

Functions can be overloaded by changing:
- Number of parameters.
- Types of parameters.
- Order of parameter types.

IMPORTANT:
Changing only the return type is NOT sufficient
for function overloading.

EXAMPLE:
*/

// Same function name, different number of parameters

fun calculate(a: Int, b: Int): Int {
    return a + b
}

fun calculate(a: Int, b: Int, c: Int): Int {
    return a + b + c
}

// Same function name, different parameter types

fun display(value: Int) {
    println("Integer value: $value")
}

fun display(value: String) {
    println("String value: $value")
}

// Same function name, different parameter order

fun showDetails(name: String, age: Int) {
    println("Name: $name, Age: $age")
}

fun showDetails(age: Int, name: String) {
    println("Age: $age, Name: $name")
}

/*
WHY USE FUNCTION OVERLOADING?

- Improves code readability.
- Allows similar operations with different inputs.
- Makes functions easier to use.

Example:

calculate(10, 20)
calculate(10, 20, 30)

Both use the same function name but different parameters.


=========================================================
4. VARARG KEYWORD
=========================================================

WHAT IS VARARG?

vararg stands for Variable Number of Arguments.

It allows a function to accept multiple arguments
without knowing the exact number in advance.

SYNTAX:

fun functionName(vararg values: Int) {
    // Code
}

IMPORTANT:
- A function can have only one vararg parameter.
- vararg allows zero or more arguments.
- Inside the function, vararg values behave like an array.
- You can use a for loop to access all values.
- Use the spread operator (*) to pass an existing array.

EXAMPLE:
*/

fun printNumbers(vararg numbers: Int) {
    println("Numbers:")

    for (number in numbers) {
        println(number)
    }
}

// Calculate the sum of multiple numbers

fun calculateSum(vararg numbers: Int): Int {
    var sum = 0

    for (number in numbers) {
        sum += number
    }

    return sum
}

// Calculate the average

fun calculateAverage(vararg numbers: Double): Double {
    if (numbers.isEmpty()) {
        return 0.0
    }

    var total = 0.0

    for (number in numbers) {
        total += number
    }

    return total / numbers.size
}

// Vararg with another parameter

fun studentMarks(name: String, vararg marks: Int) {
    println("Student: $name")

    for (mark in marks) {
        println("Mark: $mark")
    }
}

/*
SPREAD OPERATOR (*)

The spread operator is used to pass an existing array
as individual arguments to a vararg parameter.

Example:

val numbers = intArrayOf(10, 20, 30)

calculateSum(*numbers)

Without * the array cannot be passed in this way.


=========================================================
5. DEFAULT PARAMETERS AND VALUES
=========================================================

WHAT ARE DEFAULT PARAMETERS?

Default parameters are values assigned to function
parameters during function declaration.

If the caller does not provide an argument,
the default value is automatically used.

SYNTAX:

fun functionName(
    name: String = "Default"
) {
    println(name)
}

EXAMPLE:
*/

// Function with default parameter

fun welcome(name: String = "Guest") {
    println("Welcome, $name!")
}

// Multiple default parameters

fun userDetails(
    name: String = "Unknown",
    age: Int = 18,
    city: String = "India"
) {
    println("Name: $name")
    println("Age: $age")
    println("City: $city")
}

// Overriding default values

fun calculatePrice(
    price: Double,
    quantity: Int = 1
): Double {
    return price * quantity
}

/*
NAMED ARGUMENTS:

Named arguments allow us to pass values by specifying
the parameter name.

They are useful when:
- A function has many parameters.
- We want to skip some default parameters.
- We want to improve code readability.

Example:

userDetails(
    name = "Rahul",
    city = "Delhi"
)

Here:
- name is changed.
- age uses its default value.
- city is changed.


=========================================================
                 MAIN FUNCTION
=========================================================

The main() function is the entry point of a Kotlin
application.

Run this function to see all examples.
*/

fun main() {

    println("\n========== 1. FUNCTIONS ==========")

    greet()

    studentDetails("Rahul", 21)

    multiply(10, 5)


    println("\n========== 2. RETURN VALUES AND EXPRESSIONS ==========")

    val addition = addNumbers(10, 20)
    println("Addition: $addition")

    val subtraction = subtractNumbers(30, 10)
    println("Subtraction: $subtraction")

    println(getWelcomeMessage())

    println("Square: ${square(5)}")

    println("Cube: ${cube(3)}")

    println("Is adult? ${isAdult(20)}")


    println("\n========== 3. FUNCTION OVERLOADING ==========")

    println("Two numbers: ${calculate(10, 20)}")

    println("Three numbers: ${calculate(10, 20, 30)}")

    display(100)

    display("Kotlin Programming")

    showDetails("Rahul", 21)

    showDetails(21, "Rahul")


    println("\n========== 4. VARARG KEYWORD ==========")

    printNumbers(10, 20, 30, 40, 50)

    println("Sum: ${calculateSum(10, 20, 30)}")

    println("Average: ${calculateAverage(10.0, 20.0, 30.0)}")

    studentMarks("Rahul", 85, 90, 95)

    // Using spread operator

    val numbers = intArrayOf(10, 20, 30)

    println("Array Sum: ${calculateSum(*numbers)}")


    println("\n========== 5. DEFAULT PARAMETERS ==========")

    welcome()

    welcome("Rahul")

    println("\nDefault user details:")

    userDetails()

    println("\nCustom user details:")

    userDetails(
        name = "Rahul",
        age = 21,
        city = "Durg"
    )

    println("\nSkipping age using named arguments:")

    userDetails(
        name = "Amit",
        city = "Raipur"
    )

    println("\nDefault quantity:")

    println("Price: ${calculatePrice(100.0)}")

    println("\nCustom quantity:")

    println("Price: ${calculatePrice(100.0, 5)}")


    println("\n========== PROGRAM COMPLETED ==========")
}

/*
=========================================================
              IMPORTANT POINTS TO REMEMBER
=========================================================

1. fun keyword is used to declare a function.

2. Parameters are variables declared in a function.

3. Arguments are actual values passed to a function.

4. return sends a value back to the caller.

5. Unit represents the absence of a meaningful return value.

6. Single-expression functions use =.

7. Function overloading means same function name
   with different parameter lists.

8. vararg accepts a variable number of arguments.

9. The spread operator (*) passes an existing array
   to a vararg parameter.

10. Default parameters provide values automatically
    when arguments are not supplied.

11. Named arguments allow values to be passed
    using parameter names.

=========================================================
                  PRACTICE QUESTIONS
=========================================================

BEGINNER LEVEL:

1. Create a function that prints your name.

2. Create a function that adds two numbers.

3. Create a function that returns the square of a number.

4. Create a function that checks whether a number
   is even or odd.

INTERMEDIATE LEVEL:

5. Create overloaded functions to calculate the area
   of a square, rectangle and circle.

6. Create a vararg function to find the largest number.

7. Create a vararg function to calculate the average
   of multiple numbers.

8. Create a function with default parameters for
   student name, age and course.

ADVANCED LEVEL:

9. Create a calculator using function overloading.

10. Create a shopping bill calculator using vararg.

11. Create a student grade calculator using
    return values and default parameters.

=========================================================
                    END OF NOTES
=========================================================
*/
