 public class HelloApp {
    public static void main(String[] args) {

        // If no arguments
        if (args.length == 0) {
            System.out.println("Hello World");
        } else {
            // Print all names
            System.out.print("Hello ");
            
            for (int i = 0; i < args.length; i++) {
                System.out.print(args[i]);

                // Add comma except last name
                if (i < args.length - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("!");
        }
    }
}