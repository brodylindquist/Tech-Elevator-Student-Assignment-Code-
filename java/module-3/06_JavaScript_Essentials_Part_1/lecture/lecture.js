/* ***************************
 *  Variables and data types
 * ***************************
 */

// Use let for values that will change
// Use camelCase for variable names


// Use const for values that should not change
// Use uppercase for constants


// Variables are not typed, they can hold any value


// Variables that don't have a value are undefined


// null also represents an empty value, but is explicitly assigned


//Objects literals are simple key-value pairs.

// show object properties

// Use dot notation to access properties

// Using const with an object only prevents reassignment



/* *****************
 *   Type coercion
 * *****************
 */

// JavaScript will use type coercion when the type isn't what is expected
// With + if both values are numbers, it does arithmetic addition


// If one of the values is a string, it does string concatenation


// This can also happen with comparison operators
// == is loose equality, and can be true even if the types are different

// === is strict equality, and will only be true if the types are the same


// Type coercion can lead to some interesting behaviors in JavaScript


// It's best to avoid implicit type coercion and convert types explicitly.
// This is more clear and can help prevent bugs.


// Converting strings to numbers


// If string can't be converted, it will return NaN



/* ********************
 *   String methods
 * ********************
 */
// JavaScript convention prefers single quotes for strings


// Check if a string contains another string?


// Locate position of a string within another string


// Replace part of a string


// Extract part of a string
// The ending index is not included


// Convert to all uppercase and all lowercase



/* ********************
 *   Arrays and Loops
 * ********************
 */

// Create an array.


// Array size is dynamic


// Add an element to the end of the array using push


// for loop to loop through an array, i is a counter for the index


// for...of loop to loop through the array, no access to index


/* 
 * Some other array methods that modify the array instance are:
 *    pop(), unshift(), shift(), splice(), and reverse()
 */


/* 
 * Some array methods that don't modify the array instance are:
 *    includes(), indexOf(), lastIndexOf(), slice(), and join()
 */


/* ********************
  *   Functions
  * ********************
  */

/**
 * Functions declarations start with the word function.
 * They don't have a return type and the naming convention is camel-case.
 */

// Declare a `helloWorld` function with no parameters


// Call the function


// Declare a `sayHello` function that accepts a name parameter


// Call the function passing a name


// Call the function without passing a name


// Update the function to use a default value for the name parameter


/* Note: Function Overloading is not available in JavaScript. 
 * If you declare multiple functions with the same name, the earlier ones are overridden 
 * and the most recent one will be used.
*/

// Declare an `add` function to add two numbers


// Declare an `add` function to add three numbers


// Try to call the `add` function with 2 arguments


// Use "rest parameters" to pass an arbitrary number of arguments


