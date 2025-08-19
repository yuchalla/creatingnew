// import java.util.Scanner;   

// import java.util.ArrayList;

// import java.lang.reflect.Array;
// import java.util.ArrayList;

// import java.util.ArrayList;
// import java.util.Collection;
// import java.util.Collections;
// import java.util.Comparator;

// class Car implements Comparable{
//     public String brand;
//     public String model;
//     public int year;
    
//     public Car(String b, String m, int y){
//         brand = b;
//         model = m;
//         year = y;
//     }

//     public int compareTo(Object obj){
//         Car other = (Car)obj;
//         if(year < other.year) return -1;
//         if(year > other.year)  return 1;
//         return 0;   
//     }
// }

// // class SortByYear implements Comparator{
// //     public int compare(Object obj1, Object obj2){
// //         Car a = (Car) obj1;
// //         Car b = (Car) obj2;
        
// //         if (a.year < b.year) return -1;
// //         if (a.year > b.year) return 1;
// //         return 0;
// //     }
// // }

// public class Practice25{
//     public static void main(String[] args){
//         ArrayList<Car> myCars = new ArrayList<Car>();
//         myCars.add(new Car("BMW","X5",2999));
//         myCars.add(new Car("Benz","C300",2008));

//         // Comparator myComparator = new SortByYear();
//         // Collections.sort(myCars,myComparator);

//         Collections.sort(myCars);

//         for (Car c: myCars){
//             System.out.println(c.brand + " " + c.model +" " +  c.year);
//         }

//     }
// }

// public class Practice25 {
//     public static void main(String[] args){

//         // int x,y,sum;
//         // Scanner one = new Scanner(System.in);
//         // System.out.println("Enter the number");
//         // x= one.nextInt();

//         // System.out.println("Enter the second number");
//         // y= one.nextInt();
//         // sum=x+y;

//         // String ori = "ABCDEF";
//         // String clo = "";
        
//         // for(int i=0; i < ori.length();i++){
//         //     clo = ori.charAt(i) + clo;
//         // }

//         // int[] a = {1,2,4,5};
//         // int sum=0;
//         // int i;

//         // for(i=0; i< a.length;i++){
//         //     sum = sum+a[i];
//         // }

//         // String s = "hello";
//         // char[] myar = s.toCharArray();
//         // System.out.println(s);

//         // int ages[] = {20,22,34,45,1,2};
//         // int low=ages[0];

//         // for(int age : ages){
//         //     if(low > age){
//         //         low=age;
//         //     }
//         // }

//         // System.out.println(low);

//         // ArrayList<String> cars = new ArrayList<String>();
//         // cars.add("Volvo");
//         // cars.add("BMW");
//         // cars.add("Suzuki");

//         // for(String i : cars){

//         //     System.err.println(i);

//         // }

//         // enum Level{
//         //     low, medium, high
//         // }

//         // for(Level myVar : Level.values()){
//         //     System.out.println(myVar);
//         // }

//         // int randomNum = (int)(Math.random() * 101);
//         // System.out.println(randomNum);

//         // ArrayList<String> cars = new ArrayList<String>();
//         // cars.add("bmw");
//         // cars.add("volvo");
//         // cars.add("benz");

//         // ArrayList<String> brands = new ArrayList<String>();
//         // brands.add("Google");
//         // brands.add("Apple");
//         // brands.add("Sony");

//         // brands.addAll(cars);
//         // System.out.println(brands);

//         // ArrayList<Integer> num = new ArrayList<Integer>();
//         // num.ensureCapacity(15);
//         // for (int i=0;i<7;i++){
//         //     num.add(i);
//         // }
//         // System.out.println(num);

//         // }

//         // num.add(1);
//         // num.add(2);
//         // num.add(3);
//         // num.add(4);
//         // num.forEach( (n) -> {System.out.println(n);});




//     }

//     }



// Comparator<String> comparator = (s1,s2) -> s1.compareTo(s2);

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// public class Practice25 {
//     public static void main(String[] args){
//         // List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

// // Filter, transform, and collect
// // List<String> result = names.stream()
// //     .filter(name -> name.length() > 3)
// //     .map(String::toUpperCase)
// //     .collect(Collectors.toList());

// //     System.out.println(result);
//     }
// }

@FunctionalInterface
public interface Practice25 {
    int calculate(int a, int b);
    
}

