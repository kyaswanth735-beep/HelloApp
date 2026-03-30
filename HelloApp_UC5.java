
/**
 * @auther Yaswanth
 * @version 5.0
 * @since UC1
 */
public class HelloApp_UC5 {
    public static void main(String[] args) {

        // Check if user provided any names
        if (args.length > 0) {

            // Loop through arguments
            for (String name : args) {
                System.out.println("Hello " + name);
            }

        } else {
            // Default output
            System.out.println("Hello, World!");
        }
    }
}