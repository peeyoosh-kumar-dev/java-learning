// Q24. Q24StringConversion
// Convert the text "25" to an int, and a number back to a String.

public class Q24StringConversion {
    public static void main(String[] args) {
        String textNumber = "25";
        int number = Integer.parseInt(textNumber);

        int marks = 100;
        String marksText = String.valueOf(marks);

        System.out.println("String to int = " + number);
        System.out.println("int to String = " + marksText);

        System.out.println(textNumber + 1);
        System.out.println(number + 1);

    }
}

// Output
// String to int = 25
// int to String = 100
// 251
// 26