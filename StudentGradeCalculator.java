import java.util.Scanner;

public class StudentGradeCalculator {

    public static String getGrade(double percentage) {
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "F";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("====== STUDENT GRADE CALCULATOR ======");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        double total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks for subject " + i + " (out of 100): ");
            double marks = sc.nextDouble();

            // validation
            while (marks < 0 || marks > 100) {
                System.out.print("❌ Invalid marks! Enter again (0 to 100): ");
                marks = sc.nextDouble();
            }

            total += marks;
        }

        double percentage = (total / (n * 100)) * 100;
        double average = total / n;
        String grade = getGrade(percentage);

        System.out.println("\n===== RESULT =====");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total + " / " + (n * 100));
        System.out.println("Average Marks: " + average);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
