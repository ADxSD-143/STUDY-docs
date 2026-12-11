/*
***** NULL *****
*/
// Null -null represents the absence of a value

var name: String = "Rahul"
name = null  // Compilation error

var name: String? = "Rahul"
name = null  // Allowed

// Safe call operator (?.)
// Access a property or method only if the object is not null.
var name: String? = null
println(name?.length)

// Non-null assertion operator (!!) - Converts a nullable reference into a non-null reference.
var name: String? = null
println(name!!.length)
// Output: NullPointerException

// Output: NullPointerException
// Use this carefully because it can crash your application.

// Elvis operator (?:) - Provides a default value when the variable is null.
var name: String? = null
val result = name ?: "Guest"
println(result)

// Safe call with let - executes a block only when the variable in not null.
var name: String? = "Rahul"
name?.let {
    println(it.length)
}
// Output: 5

// Null checking using if
var name: String? = "Rahul"
if(name != null){
    println(name.length)
}else{
    println("Name is null")
}

// This is end of file