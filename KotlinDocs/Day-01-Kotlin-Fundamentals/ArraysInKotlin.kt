
/*
=========================================================
                 KOTLIN ARRAYS - COMPLETE NOTES
=========================================================

TOPICS:
1. What is an Array?
2. Array Declaration and Initialization
3. Accessing Array Elements
4. Modifying Array Elements
5. Array Size
6. Looping Through Arrays
7. Array Functions and Properties
8. Different Types of Arrays
9. User Input
10. Searching Elements
11. Maximum and Minimum
12. Sum and Average
13. Sorting Arrays
14. Copying Arrays
15. Multidimensional Arrays

=========================================================
1. WHAT IS AN ARRAY?
=========================================================

An array is a collection of multiple values stored
under a single variable name.

Instead of creating separate variables:

val a = 10
val b = 20
val c = 30

We can create one array:

val numbers = arrayOf(10, 20, 30)

IMPORTANT:
- Arrays store multiple elements.
- Array indexing starts from 0.
- Arrays have a fixed size.
- Array elements can be accessed using indexes.
- Elements can be modified in a mutable array.

=========================================================
2. ARRAY DECLARATION AND INITIALIZATION
=========================================================

SYNTAX:

val arrayName = arrayOf(value1, value2, value3)

EXAMPLE:
*/

fun arrayDeclaration() {

    val numbers = arrayOf(10, 20, 30, 40, 50)

    val names = arrayOf("Rahul", "Amit", "Rohit")

    println(numbers.contentToString())

    println(names.contentToString())
}

/*
OTHER WAYS TO CREATE ARRAYS:

1. arrayOf()
2. intArrayOf()
3. doubleArrayOf()
4. charArrayOf()
5. booleanArrayOf()
6. emptyArray()

EXAMPLE:
*/

fun arrayTypesExample() {

    val numbers = intArrayOf(10, 20, 30)

    val prices = doubleArrayOf(10.5, 20.5, 30.5)

    val letters = charArrayOf('A', 'B', 'C')

    val flags = booleanArrayOf(true, false, true)

    val empty = emptyArray<String>()

    println(numbers.contentToString())
    println(prices.contentToString())
    println(letters.contentToString())
    println(flags.contentToString())
    println(empty.contentToString())
}

/*
=========================================================
3. ACCESSING ARRAY ELEMENTS
=========================================================

Array elements are accessed using their index.

Index starts from 0.

Example:

Array: [10, 20, 30, 40, 50]

Index:   0   1   2   3   4

SYNTAX:

arrayName[index]

EXAMPLE:
*/

fun accessingElements() {

    val numbers = arrayOf(10, 20, 30, 40, 50)

    println(numbers[0]) // 10
    println(numbers[1]) // 20
    println(numbers[2]) // 30
    println(numbers[4]) // 50

    // Access the last element
    println(numbers.last())
}

/*
IMPORTANT:

numbers[5] will cause an IndexOutOfBoundsException
because the valid indexes are 0 to 4.

=========================================================
4. MODIFYING ARRAY ELEMENTS
=========================================================

Array elements can be modified using their index.

SYNTAX:

arrayName[index] = newValue

EXAMPLE:
*/

fun modifyingElements() {

    val numbers = arrayOf(10, 20, 30, 40)

    println("Before modification:")
    println(numbers.contentToString())

    numbers[1] = 100

    println("After modification:")
    println(numbers.contentToString())
}

/*
IMPORTANT:

val prevents reassignment of the array reference.

But it does NOT prevent modification of array elements.

Example:

val numbers = arrayOf(10, 20, 30)

numbers[0] = 100  // Allowed

numbers = arrayOf(1, 2, 3) // Not allowed


=========================================================
5. ARRAY SIZE
=========================================================

Use size to find the number of elements in an array.

EXAMPLE:
*/

fun arraySize() {

    val numbers = arrayOf(10, 20, 30, 40, 50)

    println("Array size: ${numbers.size}")

    println("Last index: ${numbers.lastIndex}")
}

/*
=========================================================
6. LOOPING THROUGH ARRAYS
=========================================================

We can use loops to access all array elements.

METHOD 1: FOR LOOP
*/

fun arrayForLoop() {

    val numbers = arrayOf(10, 20, 30, 40, 50)

    for (number in numbers) {
        println(number)
    }
}

/*
METHOD 2: FOR LOOP WITH INDEX
*/

fun arrayIndexLoop() {

    val numbers = arrayOf(10, 20, 30, 40, 50)

    for (index in numbers.indices) {

        println("Index: $index Value: ${numbers[index]}")
    }
}

/*
METHOD 3: FOR EACH
*/

fun arrayForEach() {

    val numbers = arrayOf(10, 20, 30)

    numbers.forEach { number ->
        println(number)
    }
}

/*
METHOD 4: WHILE LOOP
*/

fun arrayWhileLoop() {

    val numbers = arrayOf(10, 20, 30, 40)

    var index = 0

    while (index < numbers.size) {

        println(numbers[index])

        index++
    }
}

/*
=========================================================
7. ARRAY FUNCTIONS AND PROPERTIES
=========================================================

Useful array properties and functions:

size          -> Number of elements
first()       -> First element
last()        -> Last element
lastIndex     -> Last valid index
contains()    -> Check whether element exists
indexOf()     -> Find element index
count()       -> Count matching elements
isEmpty()     -> Check if empty
sortedArray() -> Return sorted primitive array
reversedArray()-> Return reversed primitive array

EXAMPLE:
*/

fun arrayFunctions() {

    val numbers = intArrayOf(10, 20, 30, 40, 50)

    println("Size: ${numbers.size}")

    println("First: ${numbers.first()}")

    println("Last: ${numbers.last()}")

    println("Last Index: ${numbers.lastIndex}")

    println("Contains 30: ${numbers.contains(30)}")

    println("Index of 40: ${numbers.indexOf(40)}")

    println("Count: ${numbers.count()}")

    println("Is Empty: ${numbers.isEmpty()}")

    println("Sorted: ${numbers.sortedArray().contentToString()}")

    println("Reversed: ${numbers.reversedArray().contentToString()}")
}

/*
=========================================================
8. DIFFERENT TYPES OF ARRAYS
=========================================================

Kotlin provides specialized arrays for primitive types.

IntArray       -> Int values
DoubleArray    -> Double values
FloatArray     -> Float values
LongArray      -> Long values
ShortArray     -> Short values
ByteArray      -> Byte values
CharArray      -> Char values
BooleanArray   -> Boolean values

EXAMPLE:
*/

fun differentArrays() {

    val intNumbers = intArrayOf(10, 20, 30)

    val doubleNumbers = doubleArrayOf(10.5, 20.5)

    val floatNumbers = floatArrayOf(1.5f, 2.5f)

    val longNumbers = longArrayOf(100L, 200L)

    val characters = charArrayOf('A', 'B', 'C')

    val booleanValues = booleanArrayOf(true, false)

    println(intNumbers.contentToString())
    println(doubleNumbers.contentToString())
    println(floatNumbers.contentToString())
    println(longNumbers.contentToString())
    println(characters.contentToString())
    println(booleanValues.contentToString())
}

/*
=========================================================
9. ARRAY INPUT FROM USER
=========================================================

We can take input from users and store it in an array.

readLine() reads input as a String.

toInt() converts String into Int.

EXAMPLE:
*/

fun userInputArray() {

    print("Enter array size: ")

    val size = readln().toInt()

    val numbers = IntArray(size)

    for (i in numbers.indices) {

        print("Enter number ${i + 1}: ")

        numbers[i] = readln().toInt()
    }

    println("Your array: ${numbers.contentToString()}")
}

/*
=========================================================
10. SEARCHING ELEMENTS
=========================================================

We can search an element using contains()
or indexOf().

EXAMPLE:
*/

fun searchElement() {

    val numbers = intArrayOf(10, 20, 30, 40, 50)

    val search = 30

    if (numbers.contains(search)) {

        println("$search found in array")

    } else {

        println("$search not found")
    }

    println("Index: ${numbers.indexOf(search)}")
}

// Linear Search

fun linearSearch() {

    val numbers = intArrayOf(10, 20, 30, 40, 50)

    val target = 40

    var foundIndex = -1

    for (i in numbers.indices) {

        if (numbers[i] == target) {

            foundIndex = i
            break
        }
    }

    if (foundIndex != -1) {

        println("Element found at index $foundIndex")

    } else {

        println("Element not found")
    }
}

/*
=========================================================
11. FINDING MAXIMUM AND MINIMUM
=========================================================

maxOrNull() returns the largest element.
minOrNull() returns the smallest element.

They return null for an empty array.

EXAMPLE:
*/

fun findMaximumMinimum() {

    val numbers = intArrayOf(10, 50, 20, 80, 30)

    println("Maximum: ${numbers.maxOrNull()}")

    println("Minimum: ${numbers.minOrNull()}")
}

// Finding maximum manually

fun findMaximumManually() {

    val numbers = intArrayOf(10, 50, 20, 80, 30)

    var max = numbers[0]

    for (number in numbers) {

        if (number > max) {
            max = number
        }
    }

    println("Maximum: $max")
}

/*
=========================================================
12. SUM AND AVERAGE
=========================================================

sum() calculates the total of all array elements.

Average = Sum / Number of elements.

EXAMPLE:
*/

fun calculateSumAverage() {

    val numbers = intArrayOf(10, 20, 30, 40, 50)

    val sum = numbers.sum()

    val average = if (numbers.isNotEmpty()) {
        sum.toDouble() / numbers.size
    } else {
        0.0
    }

    println("Sum: $sum")

    println("Average: $average")
}

/*
=========================================================
13. SORTING ARRAYS
=========================================================

Sorting means arranging elements in ascending
or descending order.

sortedArray() -> Ascending order
sortedArrayDescending() -> Descending order

EXAMPLE:
*/

fun sortingArray() {

    val numbers = intArrayOf(50, 10, 40, 20, 30)

    val ascending = numbers.sortedArray()

    val descending = numbers.sortedArrayDescending()

    println("Original: ${numbers.contentToString()}")

    println("Ascending: ${ascending.contentToString()}")

    println("Descending: ${descending.contentToString()}")
}

/*
=========================================================
14. COPYING ARRAYS
=========================================================

copyOf() creates a copy of an array.

copyOfRange() copies a selected range.

EXAMPLE:
*/

fun copyingArray() {

    val original = intArrayOf(10, 20, 30, 40, 50)

    val copied = original.copyOf()

    val rangeCopy = original.copyOfRange(1, 4)

    println("Original: ${original.contentToString()}")

    println("Copied: ${copied.contentToString()}")

    println("Range Copy: ${rangeCopy.contentToString()}")
}

/*
=========================================================
15. MULTIDIMENSIONAL ARRAYS
=========================================================

A multidimensional array is an array containing
other arrays.

A 2D array represents rows and columns.

EXAMPLE:

1  2  3
4  5  6
7  8  9

SYNTAX:

arrayOf(
    arrayOf(1, 2, 3),
    arrayOf(4, 5, 6)
)

EXAMPLE:
*/

fun twoDimensionalArray() {

    val matrix = arrayOf(

        intArrayOf(1, 2, 3),

        intArrayOf(4, 5, 6),

        intArrayOf(7, 8, 9)
    )

    for (row in matrix) {

        for (element in row) {

            print("$element ")
        }

        println()
    }

    println("Element at row 1, column 2: ${matrix[1][2]}")
}

/*
=========================================================
16. PRACTICE QUESTIONS
=========================================================

BEGINNER:

1. Create an array of 5 numbers and print all elements.

2. Find the size of an array.

3. Print the first and last elements.

4. Change the second element of an array.

5. Find the sum of all elements.

INTERMEDIATE:

6. Find the maximum and minimum values.

7. Count even and odd numbers.

8. Search for a particular element.

9. Reverse an array.

10. Sort an array in ascending order.

ADVANCED:

11. Find the second-largest element.

12. Remove duplicate elements.

13. Merge two arrays.

14. Find common elements in two arrays.

15. Add two matrices.

=========================================================
                    MAIN FUNCTION
=========================================================
*/

fun main() {

    println("\n===== 1. ARRAY DECLARATION =====")
    arrayDeclaration()

    println("\n===== 2. ARRAY TYPES =====")
    arrayTypesExample()

    println("\n===== 3. ACCESSING ELEMENTS =====")
    accessingElements()

    println("\n===== 4. MODIFYING ELEMENTS =====")
    modifyingElements()

    println("\n===== 5. ARRAY SIZE =====")
    arraySize()

    println("\n===== 6. FOR LOOP =====")
    arrayForLoop()

    println("\n===== 7. INDEX LOOP =====")
    arrayIndexLoop()

    println("\n===== 8. FOR EACH =====")
    arrayForEach()

    println("\n===== 9. WHILE LOOP =====")
    arrayWhileLoop()

    println("\n===== 10. ARRAY FUNCTIONS =====")
    arrayFunctions()

    println("\n===== 11. DIFFERENT ARRAY TYPES =====")
    differentArrays()

    println("\n===== 12. SEARCHING =====")
    searchElement()
    linearSearch()

    println("\n===== 13. MAXIMUM AND MINIMUM =====")
    findMaximumMinimum()
    findMaximumManually()

    println("\n===== 14. SUM AND AVERAGE =====")
    calculateSumAverage()

    println("\n===== 15. SORTING =====")
    sortingArray()

    println("\n===== 16. COPYING =====")
    copyingArray()

    println("\n===== 17. 2D ARRAY =====")
    twoDimensionalArray()

    println("\n===== ALL EXAMPLES COMPLETED =====")

    // To run the interactive input example,
    // uncomment the following line:
    // userInputArray()
}

/*
=========================================================
              IMPORTANT POINTS TO REMEMBER
=========================================================

1. Array indexing starts from 0.

2. size gives the number of elements.

3. lastIndex gives the last valid index.

4. Arrays have a fixed size.

5. Array elements can be modified.

6. val does not make array elements immutable.

7. intArrayOf() creates an IntArray.

8. forEach() can be used to iterate through arrays.

9. contentToString() prints array elements properly.

10. Array indices must be within valid bounds.

=========================================================
                    END OF NOTES
=========================================================
*/
