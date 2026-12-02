# Smart Office Management System

A menu-driven Java console application for managing common office activities.

## Features

- **Employee Management:** Add, display, update, delete, and search employees.
- **Attendance Management:** Mark attendance and view attendance records.
- **Leave Management:** Apply for leave and approve or reject pending requests.
- **Meeting Management:** Schedule and display meetings.
- **Department Management:** Add and display departments.
- **Task Management:** Assign tasks to employees and mark pending tasks as completed.
- **Background Report:** Generate an office summary using a separate Java thread.

## Technologies Used

- Java
- Object-Oriented Programming concepts (classes, objects, constructors, and methods)
- Java Collections Framework (ArrayList, List)
- Console input using Scanner
- Multithreading (Thread, Runnable, and synchronization)

## Requirements

- JDK 8 or later
- Terminal / Command Prompt

## How to Run

1. Clone or download this repository.
2. Open a terminal in the project folder.
3. Compile the source file:

   ```bash
   javac Office.java
   ```

4. Run the application:

   ```bash
   java Office
   ```

## Notes

- The application currently stores data in memory using ArrayList. Records are cleared when the program exits.
- Add an employee before marking attendance, applying for leave, or assigning a task.
- Attendance status: P for Present and A for Absent.
- Leave requests start with Pending status.
- The background report runs on a separate thread.

## Project Structure

```text
java-mini-project/
├── Office.java
└── README.md
```
