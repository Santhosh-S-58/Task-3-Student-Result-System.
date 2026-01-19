import java.util.Scanner;

public class Mark {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("Enter student name: ");
            String name = scanner.next();

            int totalMarks = 0;
            int subjects = 3;

            for (int i = 1; i <= subjects; i++) {

                System.out.print("Enter marks for subject " + i + ": ");
                int marks = scanner.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks. Enter between 0 and 100.");
                    i--;
                    continue;
                }

                totalMarks += marks;
            }

            double percentage = calculatePercentage(totalMarks, subjects);
            char grade = assignGrade(percentage);

            System.out.println("\nResult Summary");
            System.out.println("Student Name: " + name);
            System.out.println("Total Marks: " + totalMarks);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

            System.out.print("\nDo you want to enter another student? (yes/no): ");
            String choice = scanner.next();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }
        }

        scanner.close();
        System.out.println("Program ended.");
    }

    static double calculatePercentage(int totalMarks, int subjects) {
        return (double) totalMarks / subjects;
    }

    static char assignGrade(double percentage) {

        if (percentage >= 90) {
            return 'A';
        } else if (percentage >= 75) {
            return 'B';
        } else if (percentage >= 60) {
            return 'C';
        } else if (percentage >= 40) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
