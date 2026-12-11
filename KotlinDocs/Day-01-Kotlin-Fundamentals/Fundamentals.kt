/*
***** Variables *****
*/
val userName = "Alex"; // val - cannot be reassigned
var count = 0; // var - value can be changed
count = 1;

// Modifying the object val can be done
val numbers = mutableListOf(1, 2, 3) // 1, 2, 3
numbers.add(4) // 1, 2, 3, 4

// Kotlin does not allow uninitialised variables
var name; //error
val name_2; //error

/*
***** Data Types *****
*/
val firstName = "Alex" // string
val age = 25 // int

val name_3: String = "Anshu Kumar" //Explicit type annotation

// FOUR interger types
// Byte
val b: Byte = 100 // 8 bits = 1 bytes
val minByte: Byte = Byte.MIN_VALUE // -128
val maxByte: Byte = Byte.MAX_VALUE // 127

// Short
val s: Short = 1000 // 16 bits = 2 bytes
val minShort: Short = Short.MIN_VALUE // -32_768
val maxShort: Short = Short.MAX_VALUE // 32_767

// Int
val i: Int = 1000243 // 32 bits = 4 bytes
val minInt: Int = Int.MIN_VALUE // -2_147_483_648
val maxInt: Int = Int.MAX_VALUE // 2_147_483_647

// Long
val l: Long = 34234L // 64 bits = 8 bytes

// use L at the last, without it Kotlin read it as Int and throws error if it does not fit in Int
val minLong: Long = Long.MIN_VALUE // -9_223_372_036_854_775_808
val maxLong: Long = Long.MAX_VALUE //9_223_372_036_854_775_807


// Decimal Types
// Double - 64 bits = 8 bytes
// Precision = ~15-16 significant digits

// Float - 32 bytes = 4 bytes
// Precision = ~6-7 significant digits

// By Default - Kotlin assume decimal point number as Double, to make float use prefix f at last of number
val price = 9.99f


// Char
val letter = 'A'


// Boolean
val isLoggedIn = true

// Boolean Operators
// && - and
// || - or
// !var_name - not

/*
***** IF ELSE *****
*/
if(condition){

}else if(condition){

}else{

}

// shorthand
val status = if (condition) "statement for if" else "statement for else"

// Short Circuit Evaluation
// Kotlin stops as soon as the result is certain
if(isAdmin || checkDatabase()){ // checkDatabase() skipped if isAdmin = true
    println("Access")
}

// When Statement
// when as a if else
when(day){
    1-> println("Mon")
    2-> {
        println("Tue")
        updateDay()
    }
    6, 7 -> println("Weekend")
    else -> println("Other")
}

// when without an argument
when{
    temp < 0 -> println("Freezing")
    temp < 15 -> println("Cold")
    temp < 25 -> println("Comfortable")
    else -> println("Hot")
}


/*
***** LOOP *****
*/
for(item in collection){
    // code
}

// Simple range loop
for(i in 1..5){
    //code
}

// Range Variations
for(i in 1..5) // 1 2 3 4 5
for(i in 1 until 5) // 1 2 3 4
for(i in 5 downTo 1) // 5 4 3 2 1
for(i in 9 downTo 1 step 3){} // 9 6 3 1

// Looping over a list
for(fruit in fruits){
    println(fruit)
}
for((index, fruit) in fruits.withIndex()){
    println("$index : $fruit")
}

// while loop
while(condition){
    // code
}

// Labels
//In Kotlin, labels are used to identify loops, expressions, and code blocks. They are especially useful with break, continue, and return.
fun main() {
    outer@ for (i in 1..3) {
        for (j in 1..3) {
            if (j == 2) {
                break@outer
            }
            println("i=$i, j=$j")
        }
    }
}
// Output: i=1, j=1

// This is end of file