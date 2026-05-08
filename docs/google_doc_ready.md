# 📄 Final Project Report: Grade Management System (GMS)

**Course**: Java Programming Essentials  
**Status**: Final Submission (Optimized for Documentation Standards)

---

## **1. Project Overview and Objectives**
The **Grade Management System (GMS)** is a professional-grade Java application designed to eliminate manual grading errors and provide instant academic analytics. 

**Key Objectives:**
- Provide a modular architecture for student data management.
- Implement automated average and letter grade calculations.
- Ensure 100% data integrity through robust input validation.

---

## **2. Technical Compliance (How Requirements were Met)**
The system was built to exceed the basic project requirements through:
- **Array Management**: Marks for the 5 core subjects are stored in `double[]` arrays to ensure memory efficiency and index-based access.
- **Analytical Algorithms**: Custom algorithms were developed to determine Class Highs, Lows, and Averages across all subjects.
- **Search Logic**: A linear search algorithm provides O(n) lookup for student records by name.
- **Persistence**: Implemented custom CSV serialization to maintain a flat-file database.

---

## **3. Features of the System**
1.  **Student Management**: Secure record entry for student names and academic marks.
2.  **Grade Calculation**: Automated categorization (A+ to F) based on standardized thresholds.
3.  **Search Functionality**: Instant individual profile retrieval.
4.  **Reporting System**: High-level subject performance analytics.
5.  **Data Persistence**: Session-to-session data recovery.

---

## **4. Application Workflow**
The system follows a logical 4-step execution flow:
- **Phase 1 (Initialization)**: Data is loaded from `sample-data.txt`.
- **Phase 2 (Interaction)**: User navigates the menu to Add, View, or Search records.
- **Phase 3 (Analysis)**: System generates reports on class-wide performance.
- **Phase 4 (Termination)**: State is saved to storage before the program closes.

---

## **5. Advantages and Limitations**
- **Advantages**: Easy-to-use menu, reliable persistence, and clear modular logic.
- **Limitations**: CLI-based interface and fixed 5-subject structure.

---

## **6. Visual Documentation (UI Previews)**

### **Main Menu View**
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

### **Student Record (Search Results)**
```text
--- STUDENT RECORD FOUND ---
Name: Alice Johnson
Marks: Math=92.0, Science=88.0, English=95.0, History=78.0, Computer=91.0
Average: 88.80 | Grade: A
```

---

## **Conclusion**
The **Grade Management System** successfully fulfills all academic project requirements by providing a reliable and scalable solution for student record tracking.
