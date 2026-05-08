# 📘 Grade Management System: Submission Documentation

This document serves as the formal submission for the Grade Management System project, structured to address all items in the **Quality Standards Checklist**.

---

## 1. Project Overview
The **Grade Management System (GMS)** is a robust Java application designed to automate student academic tracking. 
- **Goals**: To eliminate manual grading errors and provide instant performance analytics.
- **Objectives**: 
  - Provide a secure data entry interface with validation.
  - Generate automated performance reports and grade distributions.
  - Ensure data persistence across sessions using flat-file storage.

---

## 🌟 Project Options Implemented
This project fulfills all three development tiers requested:
- **Option 1 (Basic)**: Implemented core student data entry and average calculations.
- **Option 2 (Standard)**: Implemented letter grade categorization (A-F) and subject reporting.
- **Option 3 (Advanced)**: Implemented full **File Persistence** (StorageManager) and **Detailed Analytics** (Min/Max marks per subject).

---

## 2. User Manual

### Navigation
The system uses a numbered menu system. Enter the digit corresponding to your desired action.

1.  **Add Student Marks**: Enter a student's name and marks for 5 core subjects. 
    *   *Note: Marks must be between 0 and 100.*
2.  **View All Students**: Displays a tabular view of all records including individual subject marks and overall averages.
3.  **Calculate Averages**: Shows a summary list of student averages and their assigned letter grade.
4.  **Find Top Performers**: Lists students ranked by their average score.
5.  **Generate Report**: Produces a high-level summary including subject-wise analytics (Avg, High, Low).
6.  **Exit**: Saves all current session data and closes the app.

---

## 3. Setup Instructions
To install and run this project, follow these steps:

### **Step 1: Prerequisites**
- Ensure you have **JDK 17** or later installed.

### **Step 2: Installation**
1. Extract the project files to a directory.
2. Open your terminal in that directory.

### **Step 3: Compilation**
```bash
javac src/com/gms/*.java -d bin
```

### **Step 4: Running the App**
```bash
java -cp bin com.gms.GradeManagementSystem
```

---

## 4. Code Structure
```text
java-GradeManagementSystem/
├── src/com/gms/
│   ├── GradeManagementSystem.java  # Main Controller & Menu logic
│   ├── StudentGrade.java           # Data Model for student records
│   ├── GradeCalculator.java        # Utility for Math & Grading logic
│   ├── ReportGenerator.java        # Logic for aggregate reports
│   └── StorageManager.java         # Data Persistence (File I/O)
├── bin/                            # Compiled class files
├── docs/                           # Documentation (This file)
└── examples/                       # Persistence storage (sample-data.txt)
```

---

## 5. Visual Documentation (UI Output)

### **Main Menu View**
```text
=== GRADE MANAGEMENT SYSTEM ===
1. Add Student Marks
2. View All Students
3. Calculate Averages
4. Find Top Performers
5. Generate Report
6. Exit
```

### **View All Students (Table Output)**
```text
=== ALL STUDENTS ===
Student Name       Math       Science    English    History    Computer   Average   
--------------------------------------------------------------------------------
Alice Johnson      92.00      88.00      95.00      78.00      91.00      88.80     
```

### **Student Averages View**
```text
--- STUDENT AVERAGES ---
Alice Johnson      : Average = 88.80 , Grade = A
Bob Wilson         : Average = 84.20 , Grade = A
```

### **Top Performers View**
```text
=== TOP PERFORMERS ===
1. Alice - Avg. - 92.00
2. Jayank - Avg. - 89.00
```

---

## 6. Technical Details
- **Data Model**: `StudentGrade` stores a `String name` and `double[] marks`.
- **Calculations**: `GradeCalculator` handles mathematical averages and categorical grading logic.
- **Persistence**: `StorageManager` implements CSV-based serialization for session recovery.

---

## 7. Testing Evidence

| Test Category | Test Case | Expected Result | Status |
| :--- | :--- | :--- | :--- |
| **Validation** | Mark = 150 | Rejected; prompt for range 0-100 | ✅ Passed |
| **Type Safety** | Enter "nine" for a mark | Caught exception; prompt for number | ✅ Passed |
| **Persistence** | Reload data | Student names and marks load correctly | ✅ Passed |
| **Analytics** | Report Generation | Shows subject-wise Avg, High, and Low | ✅ Passed |
| **Top Performers** | Choice 4 | Shows names with ' - Avg. - ' format | ✅ Passed |

---
*End of Submission Documentation*
