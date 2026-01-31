import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of subjects: ");
        int subject = scanner.nextInt();

        int totalMarks = 0;

        for(int i=1; i<=subject; i++){
            System.out.println("Enter marks for subject " + i + "(out of 100): ");
            int marks = scanner.nextInt();
            totalMarks += marks;
        }


        double averagePercentage = (double) totalMarks / subject;

        char grade;
        if (averagePercentage >= 90)
        {
            grade = 'A';
        }
        else if (averagePercentage >= 80){
            grade ='B';
        } 
        else if (averagePercentage >= 70){
            grade = 'C';
        }
        else if (averagePercentage >= 60){
            grade = 'D';
        }
        else {
            grade = 'F';
        }

        System.out.println("\n----- RESULT-----");
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Percentage: " + averagePercentage + "%");
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
