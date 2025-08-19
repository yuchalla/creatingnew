public class PasswordValidator {
    public static boolean isValidPassword(String password) {
        if (password.length() < 8) {  
            return false;
        }
        
        int digitCount = 0;
        for (char c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {  
                return false;
            }
            if (Character.isDigit(c)) {  
                digitCount++;
            }
        }
        
        return digitCount >= 2;  
    }


    public static void main(String[] args) {

        java.util.Scanner scanner= new java.util.Scanner(System.in);
        System.out.println("Input a password (You are agreeing to the above Terma and Conditions.) : ");
        String s=scanner.nextLine();
        System.out.println("Password: " + s + " is " + (isValidPassword(s) ? "valid" : "invalid"));
        scanner.close();
    }
}