package com.gms;

import java.io.*;
import java.util.ArrayList;

public class StorageManager {
    private static final String FILE_PATH = "examples/sample-data.txt";

    public static void saveStudents(ArrayList<StudentGrade> students) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (StudentGrade s : students) {
                StringBuilder line = new StringBuilder(s.getName());
                for (double m : s.getMarks()) {
                    line.append(",").append(m);
                }
                writer.println(line.toString());
            }
        } catch (IOException e) {
            System.err.println("❌ Error saving data: " + e.getMessage());
        }
    }

    public static ArrayList<StudentGrade> loadStudents() {
        ArrayList<StudentGrade> students = new ArrayList<>();
        File file = new File(FILE_PATH);
        
        if (!file.exists()) return students;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 6) continue;

                String name = parts[0];
                double[] marks = new double[5];
                for (int i = 0; i < 5; i++) {
                    marks[i] = Double.parseDouble(parts[i + 1]);
                }
                students.add(new StudentGrade(name, marks));
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("❌ Error loading data: " + e.getMessage());
        }
        return students;
    }
}
