/**
 * @auther Yaswanth
 * @version 5.0
 * @since UC1
 */
public class HelloApp_UC7 {
    public static void main(String[] args) {

        // Check if user provided any names as command-line arguments
        if (args.length > 0) {
            // Use String.join() to concatenate all names with ", " delimiter
            String names = String.join(", ", args);

            // Display greeting with all names
            System.out.println("Hello, " + names);
        } else {
            // No arguments provided, display default greeting
            System.out.println("Hello, World!");
        }

    }
}