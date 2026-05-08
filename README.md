# 🎓 Grade Management System (GMS)

A professional Java-based student performance tracking system designed to meet all **Quality Standards** and **Project Requirements** for academic submission.

---

## ✅ Project Requirements Alignment
This system is meticulously built to comply with the requirements outlined in the course documentation:

- [x] **Store marks in Arrays**: Student performance data is managed using primitive arrays for high efficiency.
- [x] **Calculate Averages**: automated calculation of student performance metrics.
- [x] **Grade Categorization**: Dynamic assignment of grades (A+ to F) based on standardized scales.
- [x] **Performance Reports**: Subject-wise and class-wide analytics (Avg, High, Low).
- [x] **Search Functionality**: Instant retrieval of student records by name.
- [x] **Data Persistence**: Flat-file storage to ensure no data loss between sessions.

---

## 🚀 Quick Start Guide

### 1. Prerequisites
- **Java JDK 17+**

### 2. Compilation
```bash
javac src/com/gms/*.java -d bin
```

### 3. Execution
```bash
java -cp bin com.gms.GradeManagementSystem
```

---

## 📂 Project Hierarchy
- **`src/`**: Modular source code following OOP principles.
- **`docs/`**: Full [Technical Documentation](docs/documentation.md) and [Google Doc Template](docs/google_doc_ready.md).
- **`examples/`**: Session data storage (`sample-data.txt`).

---

## 🛠 Features of the System
- **Student Management**: Robust entry with real-time input validation.
- **Grade Calculation**: Automated categorization matching Section 8 of the project doc.
- **Search Functionality**: Name-based lookup as required by Section 8.3.
- **Reporting System**: Comprehensive performance breakdowns.
- **Application Workflow**: Structured 4-step process (Start → Add → Report → Exit).