 /**
 * HelloApp - UC7 - Display "Hello" with Multiple Command-Line Arguments using
 * String.join() Method or Default Message
 *
 * UC 7: The application should accept multiple names as command-line arguments
 * and display a personalized greeting using the String.join() method.
 * If no names are provided, it should display "Hello, World!".
 *
 * Usage: java HelloApp [name1] [name2] ... [nameN]
 * - If names are provided, it will display "Hello, [Name1], [Name2], ...!" to the console.
 * - If no names are provided, it will display "Hello, World!"
 *
 * @author Developer Name
 * @version 7.0
 * @since UC1
 */

/*
 // Key Concepts for HelloApp UC7:

 // 1. String.join() Method:
 //    A built-in method used to concatenate multiple strings with a delimiter.

 // 2. Command-line Arguments:
 //    Accessing user input via args[] parameter.

 // 3. Conditional Statements:
 //    Using if to check whether arguments are provided.

 // 4. Boolean Logic:
 //    Controlling program flow based on conditions.

 // 5. Array Length:
 //    Checking args.length to determine if inputs exist.

 // 6. Code Simplification:
 //    Reducing complexity by using built-in methods instead of manual loops.

 // 7. Readability and Maintainability:
 //    Writing cleaner and shorter code that is easy to understand.

 // Sample Code for HelloApp UC7:

 // String names = "World";

 // if (args.length > 0) {
 //     names = String.join(", ", args);
 // }

 // System.out.println("Hello, " + names + "!");
*/
public class HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            String names = String.join(", ", args);
            System.out.println("Hello, " + names + "!");
        }
    }
}