// Java Student Marks Management System
import java.util.Scanner;
public class Main {
    public static void main () {
        Scanner input = new Scanner(System.in);
        System.out.println("-Welcome To Java Student Marks Management System-");
        System.out.println("Enter the number of students: ");
        int numberOfStudents = input.nextInt();
        int[] marks = new int[numberOfStudents];
        int total = 0;
        for (int i = 0 ; i < marks.length; i++) {
            System.out.println("Enter the marks for student " + (i + 1) + ": " );
            marks[i] = input.nextInt();
            total += marks[i];
        }
        int highest = marks[0];
        int lowest = marks[0];
        int passCount = 0;
        for (int i = 0 ; i < marks.length ; i ++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }
            if (marks[i] < lowest) {
                lowest = marks[i];
            }
            if (marks[i] >= 50) {
                passCount++;
            }
        }
        double average =  (double)  total / numberOfStudents;
        System.out.println();
        System.out.println("--Student Results--");
        for (int i = 0; i < marks.length; i++) {
            String grade;
            if (marks[i] <= 100 && marks[i] >= 80) {
                grade = "A";
            } else if (marks[i] <= 79  && marks[i] >= 70) {
                grade = "B";
            } else if (marks[i] <=69 && marks[i] >= 60) {
                grade = "C";
            } else if (marks[i] <=59 && marks[i] >= 50 ) {
                grade = "D";
            } else {
                grade = "F";
            }
            System.out.println("Student " + (i+1) + " -> Marks : " + marks[i] + " -> Grade : " + grade);
        }

        System.out.println();
        System.out.println("Total Marks : " + total );
        System.out.println("Average Marks : " + average );
        System.out.println("Highest Mark : " + highest);
        System.out.println("Lowest Mark : " + lowest);
        System.out.println("Students passed : " + passCount);
        input.close();



    }
}