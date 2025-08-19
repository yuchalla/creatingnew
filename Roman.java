// public class Roman {
//     public static void main(String[] args){
//         Map<Character, Integer> s= new HashMap<>();

//     }
// }

import java.util.*;
// import java.util.Map;
public class Roman{
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        for(String f : fruits){
            System.out.println(f);
        }
        fruits.add("Grape");
        for(String f : fruits){
            System.out.println(f);
        }

        fruits.remove("Mango");
        for(String f : fruits){
            System.out.println(f);
        }

        Map<Integer, Integer> s = new HashMap<>();
        s.put(1, 2);





    }
}