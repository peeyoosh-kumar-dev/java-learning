// Q15. Q15Division
// Predict the output of 10 / 3, 10 / 3.0 and 10 % 3, then run it and explain the results.

public class Q15Division {
    public static void main(String[] args) {
        // int / int drops the decimal part: 10 / 3 = 3, stored as 3.0
        double div1 = 10 / 3;

        // int / double gives a decimal result: 10 / 3.0 = 3.333...
        double div2 = 10 / 3.0;

        // % gives the remainder: 10 % 3 = 1, stored as 1.0
        double div3 = 10 % 3;

        System.out.println(div1);
        System.out.println(div2);
        System.out.println(div3);
    }
}
// Output
// 3.0
// 3.3333333333333335
// 1.0