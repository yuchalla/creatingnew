public class Employee {
    String Fname;
    String Mname;
    String Lname;
    Double Salary;
    String JoinedDate; // Changed to String

    public Employee(String firstname, String middlename, String lastname, Double amount, String jdate) {
        Fname = firstname;
        Mname = middlename;
        Lname = lastname;
        Salary = amount;
        JoinedDate = jdate;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Joe", "aa", "las", 1234.22, "12/23/2012");
        Employee e2 = new Employee("La", "Aa", "s", 34.12, "12/24/2012");
        Employee e3 = new Employee("Qwe", "saa", "lastna", 124.90, "12/25/2012");
        Employee e4 = new Employee("rtye", "aba", "laswd", 234.89, "12/26/2012");

        System.out.println(e1.Fname + " " + e1.Mname + " " + e1.Lname + " " + e1.Salary + " " + e1.JoinedDate);
        System.out.println(e2.Fname + " " + e2.Mname + " " + e2.Lname + " " + e2.Salary + " " + e2.JoinedDate);
        System.out.println(e3.Fname + " " + e3.Mname + " " + e3.Lname + " " + e3.Salary + " " + e3.JoinedDate);
        System.out.println(e4.Fname + " " + e4.Mname + " " + e4.Lname + " " + e4.Salary + " " + e4.JoinedDate);
    }
}