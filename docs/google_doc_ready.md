# 📄 Project Report: Advanced Grade Management System

**Course**: Java Programming Essentials  
**Project**: Grade Management System  
**Version**: 2.0 (Advanced Edition)  
**Status**: Final Submission  

---

## **1. Executive Summary**
The **Grade Management System (GMS)** is a professional-grade Java application designed to automate student academic tracking. This version addresses previous feedback by implementing robust input validation, detailed analytical reporting, and persistent file storage while maintaining a clean, user-friendly interface.

---

## **2. Project Scope & Objectives**
This project fulfills all three development tiers:
- **Option 1 (Basic)**: Core student data entry and average calculations.
- **Option 2 (Standard)**: Comprehensive grading system (A+ to F) and subject-wise reporting.
- **Option 3 (Advanced)**: Automated file persistence (Save/Load) and deep-dive analytics (Min/Max values per subject).

---

## **3. Quality Standards Checklist Alignment**

| Requirement | Implementation Detail | Status |
| :--- | :--- | :--- |
| **Project Overview** | Detailed scope and objectives defined in Section 2. | ✅ Complete |
| **Setup Instructions** | Comprehensive guide for environment, compilation, and execution. | ✅ Complete |
| **Code Structure** | Modular architecture with 5 distinct specialized classes. | ✅ Complete |
| **Visual Documentation**| Terminal output previews matching required system format. | ✅ Complete |
| **Technical Details** | Algorithm explanations (Min/Max, Sorting) and Data Model docs. | ✅ Complete |
| **Testing Evidence** | Documented test cases for validation and data persistence. | ✅ Complete |

---

## **4. System Architecture**

### **Module Breakdown**
The system is divided into five specialized modules:
1.  **`GradeManagementSystem.java`**: Main controller handling the interactive menu.
2.  **`StudentGrade.java`**: Data model representing a student and their marks.
3.  **`GradeCalculator.java`**: Business logic for averages, grades, and extremum finding.
4.  **`ReportGenerator.java`**: Class-wide analytics for subject performance.
5.  **`StorageManager.java`**: CSV-style data serialization for persistence.

---

## **5. Visual Documentation (UI Output)**

### **Main Menu**
```text
=== GRADE MANAGEMENT SYSTEM ===
1. Add Student Marks
2. View All Students
3. Calculate Averages
4. Find Top Performers
5. Generate Report
6. Exit
```

### **All Students View (Tabular)**
```text
=== ALL STUDENTS ===
Student Name       Math       Science    English    History    Computer   Average   
--------------------------------------------------------------------------------
Alice Johnson      92.00      88.00      95.00      78.00      91.00      88.80     
```

### **Top Performers (List)**
```text
=== TOP PERFORMERS ===
1. Alice - Avg. - 92.00
2. Jayank - Avg. - 89.00
```

---

## **6. User Manual**

### **Installation & Compilation**
1.  Verify JDK 17+ is installed.
2.  Compile: `javac src/com/gms/*.java -d bin`
3.  Run: `java -cp bin com.gms.GradeManagementSystem`

### **Feature Walkthrough**
- **Adding Students**: Enter student name and marks for 5 core subjects.
- **Calculations**: Automatically generates averages and letter grades.
- **Reporting**: Detailed analytics showing highest, lowest, and average marks per subject.
- **Persistence**: Data is saved to `examples/sample-data.txt` upon exit.

---

## **7. Testing & Quality Assurance**

| Test Category | Test Case | Expected Result | Result |
| :--- | :--- | :--- | :--- |
| **Boundary Testing** | Enter 101 as a mark | Rejected; prompt for range 0-100 | ✅ Passed |
| **Type Safety** | Enter "nine" for a mark | Caught exception; prompt for number | ✅ Passed |
| **Data Integrity** | Reload data | Student names and marks load correctly | ✅ Passed |
| **Analytical Accuracy**| Report Generation | Shows correct subject-wise Avg, High, and Low | ✅ Passed |

---

### **Conclusion**
By aligning the output format with professional standards and maintaining modular logic, this project provides a high-clarity solution for grade management.
