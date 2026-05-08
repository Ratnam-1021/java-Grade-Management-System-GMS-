package com.gms;

import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<StudentGrade> students = StorageManager.loadStudents();

    public static void main(String[] args) {
        System.out.println("✅ Loaded " + students.size() + " students from storage.");

        while (true) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = getValidInt(1, 6);

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    showAverages();
                    break;
                case 4:
                    showTopPerformers();
                    break;
                case 5:
                    ReportGenerator.generateReport(students);
                    break;
                case 6:
                    StorageManager.saveStudents(students);
                    System.out.println("✅ Data saved. Exiting... Goodbye!");
                    System.exit(0);
            }
        }
    }

    static void addStudent() {
        System.out.println("\n--- ADD STUDENT MARKS ---");

        String name;
        while (true) {
            System.out.print("Enter Student Name: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty())
                break;
            System.out.println("❌ Name cannot be empty!");
        }

        double[] marks = new double[5];
        String[] subjects = { "Mathematics", "Science", "English", "History", "Computer" };

        System.out.println("\nEnter marks for 5 subjects (out of 100):");

        for (int i = 0; i < 5; i++) {
            marks[i] = getValidDouble(subjects[i] + ": ", 0, 100);
        }

        students.add(new StudentGrade(name, marks));
        System.out.println("✅ Student marks added successfully!");
    }

    static void viewStudents() {
        if (students.size() == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n=== ALL STUDENTS ===");
        System.out.printf("%-18s %-10s %-10s %-10s %-10s %-10s %-10s\n",
                "Student Name", "Math", "Science", "English", "History", "Computer", "Average");
        System.out.println("--------------------------------------------------------------------------------");

        for (StudentGrade s : students) {
            double[] m = s.getMarks();
            double avg = GradeCalculator.calculateAverage(m);

            System.out.printf("%-18s %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f\n",
                    s.getName(), m[0], m[1], m[2], m[3], m[4], avg);
        }
    }

    static void showAverages() {
        if (students.size() == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n--- STUDENT AVERAGES ---");

        for (StudentGrade s : students) {
            double avg = GradeCalculator.calculateAverage(s.getMarks());
            String grade = GradeCalculator.getGrade(avg);

            System.out.printf("%-18s : Average = %-6.2f, Grade = %s\n",
                    s.getName(), avg, grade);
        }
    }

    static void showTopPerformers() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        ArrayList<StudentGrade> sortedList = new ArrayList<>(students);
        sortedList.sort((a, b) -> Double.compare(
                GradeCalculator.calculateAverage(b.getMarks()),
                GradeCalculator.calculateAverage(a.getMarks())));

        System.out.println("\n=== TOP PERFORMERS ===");
        for (int i = 0; i < Math.min(sortedList.size(), 5); i++) {
            double avg = GradeCalculator.calculateAverage(sortedList.get(i).getMarks());
            System.out.printf("%d. %s - Avg. - %.2f\n",
                    i + 1, sortedList.get(i).getName(), avg);
        }
    }

    static int getValidInt(int min, int max) {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input >= min && input <= max)
                    return input;
                System.out.printf("❌ Please enter a number between %d and %d: ", min, max);
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid input. Enter a number: ");
            }
        }
    }

    static double getValidDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double input = Double.parseDouble(scanner.nextLine());
                if (input >= min && input <= max)
                    return input;
                System.out.printf("❌ Mark must be between %.1f and %.1f. Try again.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a decimal number.");
            }
        }
    }
}