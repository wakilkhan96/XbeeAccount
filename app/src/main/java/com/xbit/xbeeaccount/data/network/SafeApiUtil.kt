/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network

import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject




sealed class ProcessedResponse<out T> {
    data class Success<out T>(val responseData: T) : ProcessedResponse<T>()
    data class Failed(val error: String) : ProcessedResponse<Nothing>()
    data class Error(
        var statusCode: Int? = null,
        var errorCode: String = "",
        var errorMessage: String = ""
    ) : ProcessedResponse<Nothing>()
    data object NetworkError : 	ProcessedResponse<Nothing>()
}

sealed class NetworkResponse<out T> {
    data class Success<out T>(val responseData: T) : NetworkResponse<T>()
    data class Error(
        var statusCode: Int? = null,
        var errorCode: String = "",
        var errorMessage: String = ""
    ) : NetworkResponse<Nothing>()
    data object NetworkError : 	NetworkResponse<Nothing>()
}


interface SafeApiUtil {

    suspend fun <T> performApiCall(
        apiCall: suspend () -> T
    ): NetworkResponse<T>
}

/**
 * SafeApiUtilImpl
 *
 * Constructor-injected, because Hilt needs to know how to provide instances of SafeApiUtilImpl, too
 *
 * @note: this inject constructor is necessary, if not given may produce error
 * com/xbit/xbeeaccount/XbeeAccountApplication_HiltComponents.java:133:
 * error: [Dagger/MissingBinding] com.xbit.xbeeaccount.data.network.SafeApiUtilImpl cannot be
 * provided without an @Inject constructor or an @Provides-annotated method.
 */
class SafeApiUtilImpl @Inject constructor(

) : SafeApiUtil {
    private val TAG = "SafeApiUtilImpl"

    override suspend fun <T> performApiCall(
        apiCall: suspend () -> T
    ): NetworkResponse<T> {
        return try {
            XbeeAccountLog.i(TAG, "performApiCall")
            val response = apiCall.invoke()
            if (response is Response<*> && !response.isSuccessful) {
                XbeeAccountLog.i(TAG, "performApiCall response: Failed ($response)")
                NetworkResponse.Error(404, "server_error")
            } else {
                XbeeAccountLog.i(TAG, "performApiCall response: Success")
                NetworkResponse.Success(response)
            }
        } catch (throwable: Throwable) {
            when (throwable) {
                is IOException -> NetworkResponse.NetworkError
//                is HttpException -> {
//                }
                else -> {
//                    ProcessedResponse.Error(null, throwable.message)
                    NetworkResponse.Error(403, "server_error")
                }
            }
        }
    }
}

/*
    @Binds:
    The @Binds annotation tells Hilt which implementation to use when it needs to provide an instance
    of an interface.

    The annotated function provides the following information to Hilt:
        > The function return type tells Hilt what interface the function provides instances of.
        > The function parameter tells Hilt which implementation to provide.
*/

@Module
@InstallIn(SingletonComponent::class)
abstract class SafeApiModule {
    @Binds
    abstract fun provideSafeApiUtil(safeApiUtilImpl: SafeApiUtilImpl): SafeApiUtil
}


/*
Sealed classes and interfaces
https://kotlinlang.org/docs/sealed-classes.html

In Kotlin, a sealed class is a special kind of class that restricts the hierarchy of subclasses.
It allows you to represent restricted class hierarchies, where a value can have one of the types
from a limited set, but cannot have any other type. This is particularly useful in situations where
you have a fixed set of possible types that a variable can be, makes it easier to handle different
cases in a type-safe manner.

    sealed class Result {
        data class Success(val data: String) : Result()
        data class Error(val exception: Exception) : Result()
    }

Here's what each part means:
  "Result" is a sealed class with two subclasses: "Success" and "Error".
  In Kotlin, the ":" symbol is used for inheritance. When you define a class or an interface that
  extends another class or implements an interface, you use the ":" symbol.
    > `sealed class Result` declares a sealed class named Result.
    > `data class Success(val data: String) : Result()` declares a data class Success that extends
      the sealed class Result.
    > `data class Error(val exception: Exception) : Result()` declares a data class Error that also
      extends the sealed class Result.

The ":" symbol is used to indicate that "Success" and "Error" are subclasses of "Result". This inheritance allows "Success" and "Error" to be treated as instances of "Result", making pattern matching and type safety possible when using them in a when expression.


  Here’s another basic example:

    sealed class Shape {
        class Circle(val radius: Double) : Shape()
        class Rectangle(val height: Double, val width: Double) : Shape()
        object NotAShape : Shape()
    }

    fun describeShape(shape: Shape): String {
        return when (shape) {
            is Shape.Circle -> "A circle with radius ${shape.radius}"
            is Shape.Rectangle -> "A rectangle with height ${shape.height} and width ${shape.width}"
            Shape.NotAShape -> "Not a shape"
        }
    }

In this example:
    > "Shape" is a sealed class.
    > "Circle", "Rectangle", and "NotAShape" are subclasses of Shape.
    > The "when" expression in the describeShape function can check all possible subclasses of Shape
      without needing an else clause because all subclasses are known and covered.

Key Points
    1. Restricted Inheritance: All direct subclasses of a sealed class must be declared in the same
      file as the sealed class itself, which ensures that all possible subclasses are known at
      compile time.
    2. Exhaustive when Expressions: When you use a when expression with sealed classes, it can be
    exhaustive. The compiler can verify that all possible subclasses are covered, which can help
    avoid bugs.
    3. Useful for Algebraic Data Types: Sealed classes are particularly useful for representing
    algebraic data types, which are common in functional programming.

Note:
Sealed classes can also have data classes as their subclasses, making them even more powerful
and expressive in terms of carrying data.


*/


/*

sealed class NetworkResponses<out T> {
    data class Success<out T>(val response: T) : NetworkResponses<T>()
    data class Error @JvmOverloads constructor(
        var statusCode: Int? = null,
        var content: String? = null,
        var headers: Map<String, String> = emptyMap(),
        var errorCode: String = "",
        var errorMessage: String = ""
    ) : NetworkResponses<Nothing>()
    object NetworkError : 	NetworkResponses<Nothing>()
}

In Kotlin, the out T in the declaration Sealed class NetworkResponse<out T> specifies that T is a
covariant type parameter. Covariance allows you to use a more specific type than originally
specified.

Here's what it means in detail:
Covariance (out): By marking T as out, you are saying that T can only be used in a way that it is
produced by NetworkResponse but not consumed. In other words, you can use T as a return type
(output) but not as an input type (e.g., you can't take a parameter of type T).

Usage:
Output Position: Covariant type parameters can appear only in output positions, like the return
types of functions.
Subtype Relationships: If A is a subtype of B, then NetworkResponse<A> is considered a subtype of
NetworkResponse<B>, allowing for more flexible and safe usage of the NetworkResponse class in
various contexts.
This is particularly useful when you have a hierarchy of classes and you want to ensure that your
NetworkResponse can handle a range of types in a type-safe manner.

*/



/*

Ref. https://chatgpt.com/share/837a3b9a-718b-41b6-b65a-8ee51418eefe
Type mismatch.
Required:
NetworkResponse<T>
Found:
NetworkResponse.Failed

The error you're encountering is related to a type mismatch in a generic class or function.
Specifically, it seems you are working with a NetworkResponse class that expects a generic type T,
but you are providing an instance of NetworkResponse.Failed, which doesn't match the expected type.

Here's a generic way to handle this:
Define the NetworkResponse class properly: Ensure it can handle different states
(Success, Failure, etc.) with appropriate types.

Type-checking and handling different response types: Use type checking and proper error handling to
ensure the code can handle different states of NetworkResponse.


Here’s a simplified example in Kotlin (assuming you are using Kotlin based on the syntax):

// Define the NetworkResponse class with generic type T
sealed class NetworkResponse<out T> {
    data class Success<out T>(val data: T) : NetworkResponse<T>()
    data class Failed(val error: String) : NetworkResponse<Nothing>()
}

// Function that returns a NetworkResponse
fun <T> fetchData(): NetworkResponse<T> {
    // Simulate a network call
    return NetworkResponse.Failed("Network error")
}

fun main() {
    val response: NetworkResponse<String> = fetchData()

    // Handle the response
    when (response) {
        is NetworkResponse.Success -> {
            println("Data: ${response.data}")
        }
        is NetworkResponse.Failed -> {
            println("Error: ${response.error}")
        }
    }
}

In this example:
`NetworkResponse` is a sealed class with a generic type `T`.
`Success` is a subclass of NetworkResponse with data of type `T`.
`Failed` is a subclass of NetworkResponse with an error message of type String.
`fetchData` is a function that simulates a network call and returns a NetworkResponse.
In the main function, we handle different types of NetworkResponse using a when expression.
If your setup is different, please provide more details about the `NetworkResponse` class and how you
are using it, so I can give a more precise solution.

*/
