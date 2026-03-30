/**
 * HelloApp - UC6 - Display "Hello" with Multiple Command-Line Arguments using
 * substring to Remove Trailing Delimiter
 *
 * UC 6: The application should accept multiple names as command-line arguments
 * and display a personalized greeting for each user. It uses substring to
 * remove the trailing delimiter (comma and space).
 *
 * Usage: java HelloApp [name1] [name2] ... [nameN]
 * - If names are provided, it will display "Hello, [Name1], [Name2], ...!" to the console.
 * - If no names are provided, it will display "Hello, World!"
 *
 * @author Developer Name
 * @version 6.0
 * @since UC1
 */

/*
 // Key Concepts for HelloApp UC6:

 // 1. Enhanced For Loop:
 //    A simplified way to iterate over arrays without using an index.

 // 2. StringBuilder:
 //    Used to efficiently build strings without creating multiple immutable objects.

 // 3. String Manipulation:
 //    Using methods like substring() to modify strings after building them.

 // 4. Trailing Character Removal:
 //    Removing unwanted characters (like ", ") from the end of a string.

 // 5. String Length:
 //    Using length() to determine the size of the string and trim it correctly.

 // Sample Code for HelloApp UC6:

 // StringBuilder nameBuilder = new StringBuilder();

 // for (String name : args) {
 //     nameBuilder.append(name).append(", ");
 // }

 // String name = "World";

 // if (nameBuilder.length() > 0) {
 //     name = nameBuilder.substring(0, nameBuilder.length() - 2); // remove last ", "
 // }

 // System.out.println("Hello, " + name + "!");
*/

public class HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }
        StringBuilder nameBuilder = new StringBuilder();
        for (String name : args) {
            nameBuilder.append(name).append(", ");
        }
        String names = "";
        if (nameBuilder.length() > 0) {
            names = nameBuilder.substring(0, nameBuilder.length() - 2);
        }
        System.out.println("Hello, " + names + "!");
    }
}