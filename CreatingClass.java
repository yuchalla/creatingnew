// import java.util.*;
// import java.util.stream.Collectors;

// public class CreatingClass {
//     private int id;
//     private String name;
//     private String fullName;
//     private int age;
//     private String gender;
//     private String city;
//     private int yearOfGraduation;
//     private int rank;
//     private String deptName;  // new field

//     // Constructor
//     public CreatingClass(int id, String name, String fullName, int age, String gender, String city, int yearOfGraduation, int rank, String deptName) {
//         this.id = id;
//         this.name = name;
//         this.fullName = fullName;
//         this.age = age;
//         this.gender = gender;
//         this.city = city;
//         this.yearOfGraduation = yearOfGraduation;
//         this.rank = rank;
//         this.deptName = deptName;
//     }

//     // Getters and Setters

//     public int getId() {
//         return id;
//     }

//     public void setId(int id) {
//         this.id = id;
//     }


//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }

//     public String getFullName() {
//         return fullName;
//     }

//     public void setFullName(String fullName) {
//         this.fullName = fullName;
//     }

//     public int getAge() {
//         return age;
//     }

//     public void setAge(int age) {
//         this.age = age;
//     }


//     public String getGender() {
//         return gender;
//     }

//     public void setGender(String gender) {
//         this.gender = gender;
//     }

//     public String getCity() {
//         return city;
//     }

//     public void setCity(String city) {
//         this.city = city;
//     }

//     public int getYearOfGraduation() {
//         return yearOfGraduation;
//     }

//     public void setYearOfGraduation(int yearOfGraduation) {
//         this.yearOfGraduation = yearOfGraduation;
//     }

//     public int getRank() {
//         return rank;
//     }

//     public void setRank(int rank) {
//         this.rank = rank;
//     }

//     public String getDeptName() {
//         return deptName;
//     }

//     public void setDeptName(String deptName) {
//         this.deptName = deptName;
//     }

//     // toString method for easy printing
//     // @Override
//     public String toString() {
//         return "Student{" +
//                 "id=" + id +
//                 ", name='" + name + '\'' +
//                 ", fullName='" + fullName + '\'' +
//                 ", age=" + age +
//                 ", gender='" + gender + '\'' +
//                 ", city='" + city + '\'' +
//                 ", yearOfGraduation=" + yearOfGraduation +
//                 ", rank=" + rank +
//                 ", deptName='" + deptName + '\'' +
//                 '}';
//     }


//     public static void main(String[] args) {

//         // Multiple objects in the list
//         List<CreatingClass> students = Arrays.asList(
//             new CreatingClass(1, "yugi", "YC", 27, "Male", "Suryapet", 2019, 1, "EIE")
//         );

//         // Find distinct department names
//         List<String> distinctDeptNames = students.stream()
//             .map(CreatingClass::getDeptName)
//             .filter(Objects::nonNull)
//             .distinct()
//             .collect(Collectors.toList());

//         System.out.println("Distinct departments: " + distinctDeptNames);
//     }
// }

import java.util.*;

public class CreatingClass {
    public static List<List<Integer>> findPaired(List<Integer> numbers, int targetSum){
        List<List<Integer>> result = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        Set<String> usedPairs = new HashSet<>();

        for (int num : numbers){
            int complement = targetSum - num;
            if(seen.contains(complement)){
                int small = Math.min(num, complement);
                int large= Math.max(num, complement);
                String pairkey = small + "," + large;
                if(!usedPairs.contains(pairkey)){
                    result.add(Arrays.asList(small,large));
                    usedPairs.add(pairkey);
                }
            }
            seen.add(num);
        }
        return result;

    }

    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,17);
        int targetSum = 18;
        List<List<Integer>> pairs = findPaired(numbers, targetSum);
        System.out.println(targetSum);
        for(List<Integer> pair : pairs){
            System.out.println(pair.get(0)+ " " + pair.get(1));
        }
    }
}
