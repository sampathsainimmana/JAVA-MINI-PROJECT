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

## Screenshots

Here are screenshots showing the application running in the terminal.

| Output 1 | Output 2 |
|---|---|
| ![Output 1](screenshots/Screenshot%202026-12-02%20212459.png) | ![Output 2](screenshots/Screenshot%202026-12-02%20212527.png) |

| Output 3 | Output 4 |
|---|---|
| ![Output 3](screenshots/Screenshot%202026-12-02%20212636.png) | ![Output 4](screenshots/Screenshot%202026-12-02%20212702.png) |

| Output 5 | Output 6 |
|---|---|
| ![Output 5](screenshots/Screenshot%202026-12-02%20212729.png) | ![Output 6](screenshots/Screenshot%202026-12-02%20212740.png) |

| Output 7 | Output 8 |
|---|---|
| ![Output 7](screenshots/Screenshot%202026-12-02%20212759.png) | |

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
├── README.md
└── screenshots/
    ├── Screenshot 2026-12-02 212459.png
    ├── Screenshot 2026-12-02 212527.png
    ├── Screenshot 2026-12-02 212636.png
    ├── Screenshot 2026-12-02 212702.png
    ├── Screenshot 2026-12-02 212729.png
    ├── Screenshot 2026-12-02 212740.png
    └── Screenshot 2026-12-02 212759.png
```
