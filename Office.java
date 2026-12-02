import java.util.*;

class Employee {
    int Id;
    String Name, Department;

    Employee(int Id, String Name, String Department) {
        this.Id = Id;
        this.Name = Name;
        this.Department = Department;
    }

    public String toString() {
        return "Id: " + Id + " | Name: " + Name +
               " | Department: " + Department;
    }
}

class Attendance {
    int EmployeeId;
    String Date;
    char Status;

    Attendance(int EmployeeId, String Date, char Status) {
        this.EmployeeId = EmployeeId;
        this.Date = Date;
        this.Status = Status;
    }

    public String toString() {
        String s = (Status == 'P') ? "Present" : "Absent";
        return "Employee: " + EmployeeId + " | " + s +
               " | Date: " + Date;
    }
}

class Leave {
    int EmployeeId;
    String Date, Reason, Status;

    Leave(int EmployeeId, String Date, String Reason) {
        this.EmployeeId = EmployeeId;
        this.Date = Date;
        this.Reason = Reason;
        this.Status = "Pending";
    }

    public String toString() {
        return "Employee: " + EmployeeId + " | Date: " +
               Date + " | Reason: " + Reason +
               " | Status: " + Status;
    }
}

class Meeting {
    String Title, Date, Time;

    Meeting(String Title, String Date, String Time) {
        this.Title = Title;
        this.Date = Date;
        this.Time = Time;
    }

    public String toString() {
        return "Meeting: " + Title + " | Date: " +
               Date + " | Time: " + Time;
    }
}

class Department {
    int Id;
    String Name;

    Department(int Id, String Name) {
        this.Id = Id;
        this.Name = Name;
    }

    public String toString() {
        return "Department ID: " + Id + " | Name: " + Name;
    }
}

class Task {
    int EmployeeId;
    String TaskName, Status;

    Task(int EmployeeId, String TaskName) {
        this.EmployeeId = EmployeeId;
        this.TaskName = TaskName;
        this.Status = "Pending";
    }

    public String toString() {
        return "Employee: " + EmployeeId +
               " | Task: " + TaskName +
               " | Status: " + Status;
    }
}

class Office {

    static Scanner sc = new Scanner(System.in);

    static List<Employee> Employees = new ArrayList<>();
    static List<Attendance> attendances = new ArrayList<>();
    static List<Leave> leaves = new ArrayList<>();
    static List<Meeting> meetings = new ArrayList<>();
    static List<Department> departments = new ArrayList<>();
    static List<Task> tasks = new ArrayList<>();

    static Employee findEmployee(int id) {
        for (Employee e : Employees) {
            if (e.Id == id)
                return e;
        }
        return null;
    }

    // EMPLOYEE MANAGEMENT

    static synchronized void employeeMenu() {

        while (true) {
            System.out.println("\n--- EMPLOYEE MANAGEMENT ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Back");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (findEmployee(id) != null) {
                        System.out.println("ID already exists.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    Employees.add(new Employee(id, name, dept));
                    System.out.println("Employee added successfully.");
                    break;

                case 2:
                    for (Employee e : Employees)
                        System.out.println(e);
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    Employee e = findEmployee(id);

                    if (e != null) {
                        System.out.print("Enter new Name: ");
                        e.Name = sc.nextLine();

                        System.out.print("Enter new Department: ");
                        e.Department = sc.nextLine();

                        System.out.println("Employee updated.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    id = sc.nextInt();

                    e = findEmployee(id);

                    if (e != null) {
                        Employees.remove(e);
                        System.out.println("Employee deleted.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID to search: ");
                    id = sc.nextInt();

                    e = findEmployee(id);

                    if (e != null)
                        System.out.println(e);
                    else
                        System.out.println("Employee not found.");
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ATTENDANCE MANAGEMENT

    static synchronized void attendanceMenu() {

        while (true) {
            System.out.println("\n--- ATTENDANCE MANAGEMENT ---");
            System.out.println("1. Mark Attendance");
            System.out.println("2. Display All Attendance");
            System.out.println("3. View Employee Attendance");
            System.out.println("4. Back");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (findEmployee(id) == null) {
                        System.out.println("Employee not found.");
                        break;
                    }

                    System.out.print("Enter Date (DD/MM/YYYY): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Status (P/A): ");
                    char status = Character.toUpperCase(
                        sc.nextLine().charAt(0));

                    if (status != 'P' && status != 'A') {
                        System.out.println("Invalid status.");
                        break;
                    }

                    attendances.add(new Attendance(id, date, status));
                    System.out.println("Attendance marked.");
                    break;

                case 2:
                    for (Attendance a : attendances)
                        System.out.println(a);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();

                    boolean found = false;

                    for (Attendance a : attendances) {
                        if (a.EmployeeId == id) {
                            System.out.println(a);
                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println("No records found.");
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // LEAVE MANAGEMENT

    static synchronized void leaveMenu() {

        while (true) {
            System.out.println("\n--- LEAVE MANAGEMENT ---");
            System.out.println("1. Apply Leave");
            System.out.println("2. Display Leave Requests");
            System.out.println("3. Approve/Reject Leave");
            System.out.println("4. Back");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (findEmployee(id) == null) {
                        System.out.println("Employee not found.");
                        break;
                    }

                    System.out.print("Enter Leave Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Reason: ");
                    String reason = sc.nextLine();

                    leaves.add(new Leave(id, date, reason));
                    System.out.println("Leave applied successfully.");
                    break;

                case 2:
                    for (Leave l : leaves)
                        System.out.println(l);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;

                    for (Leave l : leaves) {
                        if (l.EmployeeId == id &&
                            l.Status.equals("Pending")) {

                            System.out.print("Enter A to Approve or R to Reject: ");
                            char s = Character.toUpperCase(
                                sc.nextLine().charAt(0));

                            if (s == 'A') {
                                l.Status = "Approved";
                            } else if (s == 'R') {
                                l.Status = "Rejected";
                            } else {
                                System.out.println("Invalid choice.");
                                break;
                            }

                            System.out.println("Leave status updated.");
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Pending request not found.");
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // MEETING MANAGEMENT

    static synchronized void meetingMenu() {

        while (true) {
            System.out.println("\n--- MEETING MANAGEMENT ---");
            System.out.println("1. Schedule Meeting");
            System.out.println("2. Display Meetings");
            System.out.println("3. Back");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Meeting Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Time: ");
                    String time = sc.nextLine();

                    meetings.add(new Meeting(title, date, time));
                    System.out.println("Meeting scheduled.");
                    break;

                case 2:
                    for (Meeting m : meetings)
                        System.out.println(m);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // DEPARTMENT MANAGEMENT

    static synchronized void departmentMenu() {

        while (true) {
            System.out.println("\n--- DEPARTMENT MANAGEMENT ---");
            System.out.println("1. Add Department");
            System.out.println("2. Display Departments");
            System.out.println("3. Back");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Department ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department Name: ");
                    String name = sc.nextLine();

                    departments.add(new Department(id, name));
                    System.out.println("Department added.");
                    break;

                case 2:
                    for (Department d : departments)
                        System.out.println(d);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // TASK MANAGEMENT

    static synchronized void taskMenu() {

        while (true) {
            System.out.println("\n--- TASK MANAGEMENT ---");
            System.out.println("1. Assign Task");
            System.out.println("2. Display Tasks");
            System.out.println("3. Update Task Status");
            System.out.println("4. Back");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (findEmployee(id) == null) {
                        System.out.println("Employee not found.");
                        break;
                    }

                    System.out.print("Enter Task Name: ");
                    String name = sc.nextLine();

                    tasks.add(new Task(id, name));
                    System.out.println("Task assigned.");
                    break;

                case 2:
                    for (Task t : tasks)
                        System.out.println(t);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;

                    for (Task t : tasks) {
                        if (t.EmployeeId == id &&
                            t.Status.equals("Pending")) {

                            t.Status = "Completed";
                            System.out.println("Task completed.");
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Pending task not found.");
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // MAIN METHOD

    public static void main(String args[]) {

        while (true) {

            System.out.println("\n===== SMART OFFICE MANAGEMENT SYSTEM =====");
            System.out.println("1. Employee Management");
            System.out.println("2. Attendance Management");
            System.out.println("3. Leave Management");
            System.out.println("4. Meeting Management");
            System.out.println("5. Department Management");
            System.out.println("6. Task Management");
            System.out.println("7. Generate Background Report");
            System.out.println("8. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    employeeMenu();
                    break;

                case 2:
                    attendanceMenu();
                    break;

                case 3:
                    leaveMenu();
                    break;

                case 4:
                    meetingMenu();
                    break;

                case 5:
                    departmentMenu();
                    break;

                case 6:
                    taskMenu();
                    break;

                case 7:
                    Thread t = new Thread(new Runnable() {
                        public void run() {
                            synchronized (Office.class) {
                                System.out.println(
                                    "\n--- OFFICE BACKGROUND REPORT ---");
                                System.out.println("Employees: " + Employees.size());
                                System.out.println("Attendance Records: " + attendances.size());
                                System.out.println("Leave Requests: " + leaves.size());
                                System.out.println("Meetings: " + meetings.size());
                                System.out.println("Departments: " + departments.size());
                                System.out.println("Tasks: " + tasks.size());
                                System.out.println("Report generated by: " +
                                    Thread.currentThread().getName());
                            }
                        }
                    });

                    t.start();
                    break;

                case 8:
                    System.out.println("Exiting Smart Office System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}