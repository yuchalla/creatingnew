// public class TodaySession {
//     public static void main(String[] args){
//     String v = "a1b2bc3";
//     String[] sq= v.split("");
//     // String[] s= "";
//     for(int i=0; i<sq.length;i++){
//         if(!Character.isDigit(i)){
//             // System.out.println("Yes");
//             String s= s+sq[i];
//         }
//     }


//     }

// }

public class TodaySession {
    public static void main(String[] args){
        String s= "this is java class";
        String[] words= s.split(" ");
        String newword="";
        for(int i=0;i< words.length;i++){
            newword= newword+" "+rev(words[i]);
        }
        System.out.println(newword.trim());
    }
    public static String rev(String word){
        String newword="";

        for (int j=word.length()-1;j>=0;j--){
            newword = newword+word.charAt(j);
        }
        return newword;

    }
}