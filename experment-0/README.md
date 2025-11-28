# DSE Management System

**A Unified Academic Resource & Department Operations Platform**

## Project Information

**Project Title:** DSE Management System (DSEM)

**Team Leader:** Saiful Islam (ID: 2305024)

**Team Members:**
- Mazed Ul Haque
- Rejaul Haque
- Umme Aiman Jim
- Milon Ibne Shoaib Rongon
- Galiba Ferdous Labonno
- Shohanur Rahman Shohan

**Submitted to:** Md. Abul Ala Walid, Lecturer, Data Science & Engineering

---

## Introduction

The Department of Data Science and Engineering (DSE) Management System is a comprehensive desktop application designed to serve as the official digital information center for the department. It addresses the challenges of accessing materials, notices, semester outlines, and departmental updates through a single, organized platform.

## Features

### 1. Faculty Information Module
- ✅ Faculty profiles with detailed information
- ✅ Academic qualifications and background
- ✅ Research areas and publications
- ✅ Contact information
- ✅ Office hours and consultation times
- ✅ Add, edit, and delete faculty members

### 2. Academic Resource Module
- ✅ Course management (add, edit, delete courses)
- ✅ Class schedules (daily, weekly, semester-wise)
- ✅ Course outlines management
- ✅ File upload system for:
  - Lecture slides & notes (PDF)
  - Class notes (handwritten)
  - Books & references
  - Previous exam questions (Q-bank)
- ✅ Resource file browser and opener

### 3. Department Operation Module
- ✅ Mission and Vision
- ✅ Department History
- ✅ Complete Curriculum
- ✅ Credit Structure
- ✅ Lab Information
- ✅ Seminar & Library Resources
- ✅ Department Achievements

### 4. Notice & Announcement Module
- ✅ Official department notices
- ✅ Important announcements (highlighted)
- ✅ Category-based notices (Official, Important, Class Cancellation, Exam, Event, Workshop)
- ✅ Date-stamped notices
- ✅ Add, edit, and delete notices

## System Architecture

The application follows a **three-tier architecture**:

1. **Presentation Layer (Frontend)**
   - Java Swing-based GUI
   - Modern, user-friendly interface
   - Responsive components

2. **Application Layer (Logic Controller)**
   - Handles all business logic
   - Manages data operations
   - Coordinates between UI and data layer

3. **Data Layer (Storage System)**
   - Folder-based resource storage
   - Serialized data files (.dat)
   - Organized directory structure

## Technology Stack

- **Programming Language:** Java
- **Framework/UI:** Java Swing
- **Data Storage:** Java Serialization (.dat files)
- **IDE:** NetBeans (recommended)

## Project Structure

```
project/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── dsemanagement/
│                   ├── DSEManagementSystem.java    # Main application
│                   ├── model/
│                   │   ├── Faculty.java
│                   │   ├── Notice.java
│                   │   ├── Course.java
│                   │   └── DepartmentInfo.java
│                   ├── ui/
│                   │   ├── FacultyPanel.java
│                   │   ├── AcademicResourcePanel.java
│                   │   ├── DepartmentOperationPanel.java
│                   │   └── NoticePanel.java
│                   └── util/
│                       └── DataManager.java
├── data/                                      # Auto-created data directory
│   ├── faculty.dat
│   ├── notices.dat
│   ├── courses.dat
│   ├── department.dat
│   └── resources/
│       ├── lecture_slides/
│       ├── class_notes/
│       ├── course_outlines/
│       ├── exam_questions/
│       └── books_references/
├── run.bat                                    # Windows run script
└── README.md
```

## Requirements

- **Java JDK 8 or higher**
- **No external dependencies** (uses only standard Java libraries)

## How to Run

### Option 1: Using the Batch Script (Windows)

Simply double-click `run.bat` or run from command prompt:
```bash
run.bat
```

### Option 2: Manual Compilation

1. Navigate to the project directory:
   ```bash
   cd "d:\java with neatbeans\project"
   ```

2. Compile all Java files:
   ```bash
   javac -d bin -sourcepath src/main/java src/main/java/com/dsemanagement/**/*.java
   ```

3. Run the application:
   ```bash
   java -cp bin com.dsemanagement.DSEManagementSystem
   ```

### Option 3: Using NetBeans IDE

1. Open NetBeans IDE
2. File → Open Project → Select the project folder
3. Right-click on `DSEManagementSystem.java` → Run File
4. Or click the Run button (▶) in the toolbar

## Usage Guide

### Adding Faculty Members
1. Go to **Faculty Information** tab
2. Click **Add New** button
3. Fill in the required information
4. Click **Add** to save

### Managing Courses
1. Go to **Academic Resources** tab
2. Click **Add Course** to add a new course
3. Select a course to view/edit its schedule
4. Use the resource dropdown to upload/view files

### Uploading Resources
1. Go to **Academic Resources** tab
2. Select resource type from dropdown (Lecture Slides, Class Notes, etc.)
3. Click **Upload File** button
4. Select the file to upload
5. Files will be organized in the `data/resources/` directory

### Managing Notices
1. Go to **Notices & Announcements** tab
2. Click **Add Notice** to create a new notice
3. Select category and mark as important if needed
4. Edit or delete existing notices as needed

### Department Information
1. Go to **Department Operations** tab
2. Navigate through different tabs (Mission & Vision, History, etc.)
3. Edit the information as needed
4. Click **Save All Changes** to persist

## Data Storage

All data is automatically saved in the `data/` directory:
- **Faculty data:** `data/faculty.dat`
- **Notices:** `data/notices.dat`
- **Courses:** `data/courses.dat`
- **Department Info:** `data/department.dat`
- **Resources:** `data/resources/` (organized by type)

## Features Highlights

- ✅ **Centralized Information:** All departmental information in one place
- ✅ **Easy Navigation:** Tabbed interface for quick access
- ✅ **File Management:** Upload and organize academic resources
- ✅ **Persistent Storage:** All data automatically saved
- ✅ **Modern UI:** Clean, professional design
- ✅ **No Database Required:** Uses file-based storage
- ✅ **Cross-Platform:** Works on Windows, macOS, and Linux

## Future Enhancements

The system is designed to support future upgrades:
- Student login portal
- Grade/result checking
- Internal messaging system
- Automated assignment submission
- Chatbot for new student orientation
- Database integration (MySQL) option

## Troubleshooting

### Application won't start
- Ensure Java JDK 8+ is installed
- Check that all source files are present
- Verify compilation completed successfully

### Files not uploading
- Check write permissions in the project directory
- Ensure `data/resources/` directories exist
- Verify sufficient disk space

### Data not persisting
- Check that `data/` directory is writable
- Ensure no other instance of the application is running
- Check for error messages in console

## License

This project is developed for academic purposes by the DSE Management System (DSEM) team.

## Contact

For issues or questions, please contact the project team.

---

**© 2024 DSE Management System | Project Team - DSEM**
