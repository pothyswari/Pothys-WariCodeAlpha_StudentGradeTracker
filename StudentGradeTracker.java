import java.util.Scanner;
import java.util.ArrayList;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> reports = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int s = 1; s <= n; s++) {

            System.out.println("\nStudent " + s);

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int[] marks = new int[3];

            String[] subjects = {"Java", "SQL", "Python"};

            int total = 0;
            int highest = 0;
            int lowest = 100;

            for (int i = 0; i < 3; i++) {

                System.out.print("Enter " + subjects[i] + " marks: ");
                marks[i] = sc.nextInt();

                total = total + marks[i];

                if (marks[i] > highest) {
                    highest = marks[i];
                }

                if (marks[i] < lowest) {
                    lowest = marks[i];
                }
            }

            sc.nextLine();

            double average = total / 3.0;

            char grade;

            if (average >= 90) {
                grade = 'A';
            } else if (average >= 80) {
                grade = 'B';
            } else if (average >= 70) {
                grade = 'C';
            } else if (average >= 60) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            String report = "Name: " + name
                    + " | Total: " + total
                    + " | Average: " + average
                    + " | Highest: " + highest
                    + " | Lowest: " + lowest
                    + " | Grade: " + grade;

            reports.add(report);
        }

        System.out.println("\n===== ALL STUDENT REPORTS =====");

        for (String report : reports) {
            System.out.println(report);
        }

        sc.close();
    }
 }