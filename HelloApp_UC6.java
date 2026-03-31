
/**
 * @auther Yaswanth
 * @version 5.0
 * @since UC1
 */

public class HelloApp_UC6 {
        public static void main(String[] args) {

            // Check if user provided any names as command-line arguments
            if (args.length > 0) {
                // Build greeting string with delimiter
                String greeting = "Hello, ";

                // Use enhanced for loop to concatenate all names with delimiter
                for (String name : args) {
                    greeting = greeting + name + ", ";
                }

                // Remove trailing delimiter using substring
                // substring(0, length-2) removes last 2 characters (comma and space)
                greeting = greeting.substring(0, greeting.length() - 2);

                // Display the final greeting
                System.out.println(greeting);
            } else {
                // No arguments provided, display default greeting
                System.out.println("Hello, World!");
            }

        }
    }
