// Q11. Q11UserInput
// Take your name and age as input using Scanner and print them.

import java.util.Scanner;

public class Q11UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt();
        System.out.println("Your name is " + name);
        System.out.println("Your age is " + age);
        sc.close();
    }
}
// Output
// Name: Peeyoosh Kumar
// Age: 24
// Your name is Peeyoosh Kumar
// Your age is 24