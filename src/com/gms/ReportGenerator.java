package com.gms;

import java.util.ArrayList;

public class ReportGenerator {

    public static void generateReport(ArrayList<StudentGrade> students) {
        if (students.size() == 0) {
            System.out.println("No data available!");
            return;
        }

        System.out.println("\n=== PERFORMANCE REPORT ===");
        System.out.println("Total Students: " + students.size());

        String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};

        // 📊 Subject Analytics
        System.out.println("\n📊 SUBJECT ANALYTICS:");
        for (int i = 0; i < 5; i++) {
            double sum = 0;
            double max = students.get(0).getMarks()[i];
            double min = students.get(0).getMarks()[i];
            
            for (StudentGrade s : students) {
                double mark = s.getMarks()[i];
                sum += mark;
                if (mark > max) max = mark;
                if (mark < min) min = mark;
            }
            double avg = sum / students.size();
            System.out.printf("• %-12s: Avg=%.2f, High=%.1f, Low=%.1f\n", 
                    subjects[i], avg, max, min);
        }

        // 🏆 Top Performers
        System.out.println("\n🏆 TOP PERFORMERS:");
        students.sort((a, b) -> Double.compare(
                GradeCalculator.calculateAverage(b.getMarks()),
                GradeCalculator.calculateAverage(a.getMarks())
        ));

        for (int i = 0; i < students.size(); i++) {
            double avg = GradeCalculator.calculateAverage(students.get(i).getMarks());
            System.out.printf("%d. %s - Avg. - %.2f\n",
                    i + 1, students.get(i).getName(), avg);
        }

        // 📈 Grade Distribution
        int a = 0, b = 0, c = 0, d = 0, f = 0;

        for (StudentGrade s : students) {
            String grade = GradeCalculator.getGrade(
                    GradeCalculator.calculateAverage(s.getMarks())
            );

            switch (grade) {
                case "A+":
                case "A": a++; break;
                case "B": b++; break;
                case "C": c++; break;
                case "D": d++; break;
                default: f++;
            }
        }

        System.out.println("\n📈 GRADE DISTRIBUTION:");
        System.out.println("• A Grade: " + a);
        System.out.println("• B Grade: " + b);
        System.out.println("• C Grade: " + c);
        System.out.println("• D Grade: " + d);
        System.out.println("• F Grade: " + f);
    }
}