// Q25. Q25NamingRules
// Try a few variable names, including invalid ones, and note the naming rules.


public class Q25NamingRules {
    public static void main(String[] args) {

        // Valid variable names
        int age = 24;
        String studentName = "Peeyoosh";
        double _price = 99.50;
        int marks25 = 85;
        int $salary = 30000;

        // Print valid variables
        System.out.println("Age = " + age);
        System.out.println("Student Name = " + studentName);
        System.out.println("Price = " + _price);
        System.out.println("Marks = " + marks25);
        System.out.println("Salary = " + $salary);

        // Invalid variable names (examples)
        // int 25age = 24;       // Cannot start with number
        // int student name;    // Spaces not allowed
        // int class = 10;      // Reserved keyword
        // int my-name = 100;   // Hyphen not allowed

        // Names are case-sensitive: age and Age are different.
        // Use camelCase for variables: studentName.
        // _ and $ at the start are legal, but avoid them in normal code.
    }
}
// Output
// Age = 24
// Student Name = Peeyoosh
// Price = 99.5
// Marks = 85
// Salary = 30000