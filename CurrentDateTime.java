import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CurrentDateTime {
    /**
     * Displays the current date and time in specified format
     */
    public static void displayDateTime() {
        // Get current date and time
        LocalDateTime now = LocalDateTime.now();
        
        // Create formatter
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE MMMM dd, yyyy HH:mm:ss");
        
        // Format and display
        String formattedDateTime = now.format(formatter);
        System.out.println("Current date and time: " + formattedDateTime);
    }

    // The main method must have exactly this signature to be recognized by Java
    public static void main(String[] args) {
        displayDateTime();
    }
}