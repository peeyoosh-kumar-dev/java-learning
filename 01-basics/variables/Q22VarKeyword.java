// Q22. Q22VarKeyword
// Use var to declare three variables. When is it not allowed?

public class Q22VarKeyword {
    public static void main(String[] args) {

        var name = "Peeyoosh";
        var age = 24;
        var price = 99.50;

        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
        System.out.println("Price = " + price);

        // var number;       // Error: Initial value required
        // var value = null; // Error: Cannot determine data type

        // var cannot change its data type.
        var number = 100;
        number = 200;
        // number = "Hello"; // Error: String cannot be assigned to int

        // var works only for local variables (in methods, blocks and loops).
        // It is not allowed for fields, method parameters or return types,
        // because Java finds the type of var only from a local variable's value.
    }
}
// Output
// Name = Peeyoosh
// Age = 24
// Price = 99.5
