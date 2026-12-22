// Q6. Q06SwapWithTemp
// Swap two numbers using a third variable.

public class Q06SwapWithTemp {
    public static void main(String[] args) {
        int firstNumber = 22;
        int secondNumber = 78;
        System.out.println("Before Swap");
        System.out.println("firstNumber = " + firstNumber + ", secondNumber = " + secondNumber);
        int temp = firstNumber;
        firstNumber = secondNumber;
        secondNumber = temp;

        System.out.println("After Swap");
        System.out.println("firstNumber = " + firstNumber + ", secondNumber = " + secondNumber);
    }
}
// Output
// Before Swap
// firstNumber = 22, secondNumber = 78
// After Swap
// firstNumber = 78, secondNumber = 22