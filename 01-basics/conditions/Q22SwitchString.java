// Q22. Q22SwitchString
// Take a command as input ("start", "stop" or "pause") and
// print a message for each, using switch on a String.

import java.util.Scanner;

public class Q22SwitchString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a command (start, stop or pause): ");
        String command = scanner.nextLine().trim();

        switch (command) {
            case "start":
                System.out.println("Starting...");
                break;
            case "stop":
                System.out.println("Stopping...");
                break;
            case "pause":
                System.out.println("Paused.");
                break;
            default:
                System.out.println("Unknown command!");
        }

        scanner.close();
    }
}
// Output 1
// Enter a command (start, stop or pause): start
// Starting...

// Output 2
// Enter a command (start, stop or pause): stop
// Stopping...

// Output 3
// Enter a command (start, stop or pause): pause
// Paused.

// Output 4
// Enter a command (start, stop or pause): continue
// Unknown command!