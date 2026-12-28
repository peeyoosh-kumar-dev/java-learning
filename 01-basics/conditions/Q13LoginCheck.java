// Q13. Q13LoginCheck
// Store a correct username and password in variables. Take both as input and print "Login successful" or 
// "Wrong username or password". Compare strings with equals().

import java.util.Scanner;

public class Q13LoginCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String correctUsername = "Peeyoosh";
        String correctPassword = "PK12345";

        System.out.print("Enter Username = ");
        String username = scanner.nextLine();
        if (!username.matches("[a-zA-Z]+")) {
            System.out.println("Username must contain only letters.");
            scanner.close();
            return;
        }

        System.out.print("Enter Password = ");
        String password = scanner.nextLine();
        if (!password.matches("[a-zA-Z0-9]+")) {
            System.out.println("Password must contain only letters & digits.");
            scanner.close();
            return;
        }

        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Wrong username or password");
        }

        scanner.close();
    }
}
// Output 1
// Enter Username = Peeyoosh
// Enter Password = PK12345
// Login Successful

// Output 2
// Enter Username = Manish
// Enter Password = PK12345
// Wrong username or password

// Output 3
// Enter Username = Peeyoosh
// Enter Password = 12345mjej
// Wrong username or password

// Output 4
// Enter Username = 124ff33
// Username must contain only letters.

// Output 5
// Enter Username = Peeyoosh
// Enter Password = -2773op
// Password must contain only letters & digits.

// Output 6
// Enter Username = peeyoosh
// Enter Password = PK12345
// Wrong username or password