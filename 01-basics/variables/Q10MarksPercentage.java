// Q10. Q10MarksPercentage
// Store marks of 5 subjects and print the total and percentage.

public class Q10MarksPercentage {
    public static void main(String[] args) {
        int englishMarks = 78;
        int mathematicsMarks = 85;
        int physicsMarks = 69;
        int chemistryMarks = 91;
        int psychologyMarks = 74;
        int totalMarks = englishMarks + mathematicsMarks + physicsMarks + chemistryMarks + psychologyMarks;
        double percentage = ((double) totalMarks /500)*100;
        System.out.println("Total_Marks = " + totalMarks);
        System.out.printf("Percentage = %.2f%%%n", percentage);
    }
}
// Output
// Total_Marks = 397
// Percentage = 79.40%