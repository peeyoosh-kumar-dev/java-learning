// Q13. Q13TimeConverter
// Convert a number of seconds into hours, minutes and seconds.

import java.util.Scanner;

public class Q13TimeConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of seconds = ");
        int totalSeconds = sc.nextInt();

        int hours = totalSeconds / 3600;

        int remainingSeconds = totalSeconds % 3600;

        int minutes = remainingSeconds / 60;

        int seconds = remainingSeconds % 60;

        System.out.println("Hours:Minutes:Seconds");
        System.out.printf("%02d:%02d:%02d%n", hours, minutes, seconds);

        sc.close();
    }
}
// Output 1
// Enter the number of seconds = 8653
// Hours:Minutes:Seconds
// 02:24:13

// Output 2
// Enter the number of seconds = 200
// Hours:Minutes:Seconds
// 00:03:20