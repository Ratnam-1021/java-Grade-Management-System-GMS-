# 📘 Grade Management System: Submission Documentation

This document serves as the formal submission for the Grade Management System project, structured to address all **Project Requirements** and **Documentation Standards**.

---

## 1. Project Overview and Objectives
The **Grade Management System (GMS)** is a comprehensive Java application built to automate student academic tracking.
- **Goal**: To provide a reliable, scalable, and user-friendly academic management solution.
- **Objectives**:
  - Implement robust data storage using arrays.
  - Automate complex grading and performance calculations.
  - Provide instant search and class-wide reporting.

---

## 2. Technical Requirements Compliance
The project satisfies all mandatory technical criteria:
- **Array-Based Storage**: Marks are stored in fixed-size arrays within the `StudentGrade` class.
- **Extremum Detection**: Logic implemented to detect the highest and lowest marks per subject.
- **Validation**: All user inputs are sanitized to prevent crashes or logical errors.
- **Persistence**: Data is serialized to `sample-data.txt` using the `StorageManager`.

---

## 3. Application Workflow
Following the standardized process:
1.  **Step 1 - Start the Program**: User launches the JAR/Class file.
2.  **Step 2 - Add Student Records**: User enters names and validates marks for 5 core subjects.
3.  **Step 3 - Generate Reports**: System calculates Averages, Categories, and Subject-wise Highs/Lows.
4.  **Step 4 - Exit the Program**: System saves state and terminates safely.

---

## 4. Setup and Installation Instructions

### **Prerequisites**
- Java JDK 17 or higher.

### **Compilation**
```bash
javac src/com/gms/*.java -d bin
```

### **Running the System**
```bash
java -cp bin com.gms.GradeManagementSystem
```

---

## 5. Code Structure Explanation
- **`GradeManagementSystem.java`**: Main Controller handling the menu and I/O.
- **`StudentGrade.java`**: Data Model for student profiles.
- **`GradeCalculator.java`**: Utility for Averages and Grade Categorization.
- **`ReportGenerator.java`**: Logic for generating class-wide performance reports.
- **`StorageManager.java`**: Persistence logic for CSV-based file handling.

---

## 6. Visual Documentation (Screenshots Representations)

### **Main Menu**
```text
=== GRADE MANAGEMENT SYSTEM ===
1. Add Student Marks
2. View All Students
3. Calculate Averages
4. Find Top Performers
5. Generate Report
6. Search Student
7. Exit
```

### **Grade Calculation Scale**
| Average Marks | Grade |
| :--- | :--- |
| 90 – 100 | A+ |
| 80 – 89 | A |
| 70 – 79 | B |
| 60 – 69 | C |
| 50 – 59 | D |
| Below 50 | F |

---

## 7. Advantages and Limitations

### **Advantages**
- Modular and easy-to-maintain code.
- Reliable input validation.
- Persistent storage for long-term tracking.

### **Limitations**
- Console-based interface (CLI).
- Fixed number of subjects (5).
- No external database integration.

---
*End of Submission Documentation*
