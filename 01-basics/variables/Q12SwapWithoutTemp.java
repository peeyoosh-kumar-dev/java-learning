// Q12. Q12SwapWithoutTemp
// Swap two numbers without a third variable.

public class Q12SwapWithoutTemp {
    public static void main(String[] args) {
        int firstNumber = 10;
        int secondNumber = 20;
        System.out.println("Before Swap");
        System.out.println("firstNumber = " + firstNumber + " & secondNumber = " + secondNumber);

        firstNumber = firstNumber + secondNumber;
        secondNumber = firstNumber - secondNumber;
        firstNumber = firstNumber - secondNumber;

        System.out.println("After Swap");
        System.out.println("firstNumber = " + firstNumber + " & secondNumber = " + secondNumber);
    }
}
// Output
// Before Swap
// firstNumber = 10 & secondNumber = 20
// After Swap
// firstNumber = 20 & secondNumber = 10