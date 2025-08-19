import java.util.Scanner;
public class CharcheckVowel {

        public static boolean areAllVowels(String str) {
            // Convert string to lowercase to handle both upper and lower case vowels
            str = str.toLowerCase();
            
            // Check if string is empty
            if (str.isEmpty()) {
                return false;
            }
            
            // Check each character
            for (char c : str.toCharArray()) {
                if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u') {
                    return false;
                }
            }
            
            return true;
        }
    
        public static void main(String[] args){

            Scanner scanner=new Scanner(System.in);
            String v= scanner.nextLine();
            boolean qw= areAllVowels(v);
            System.out.println("Check all the charactor of tho nald ntring aro Vownln or not!" );
            System.out.println(qw);
            scanner.close();
    
        }
    }


