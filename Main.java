import java.util.Locale;
import java.util.Scanner;

public class Main {

    // Step 27: arrays and their counters. They are static so the static helper methods can reach them.
    static Student[] students = new Student[10];
    static int studentCount = 0;

    static Teacher[] teachers = new Teacher[10];
    static int teacherCount = 0;

    static Course[] courses = new Course[10];
    static int courseCount = 0;

    static UniversityGroup[] groups = new UniversityGroup[10];
    static int groupCount = 0;

    // Kept separate from the Student array this week
    static GraduateStudent graduateStudent;

    public static void main(String[] args) {

        // Steps 14-15: create people and test inherited methods
        Student s1 = new Student("Aliya", 20, 3.5);
        Student s2 = new Student("Daniyar", 21, 3.7);
        Student s3 = new Student("Madina", 19, 3.6);
        Teacher t1 = new Teacher("Serik", 45, "Software Engineering", 850000);
        Teacher t2 = new Teacher("Ainur", 38, "Mathematics", 700000);

        addStudent(s1);
        addStudent(s2);
        addStudent(s3);
        addTeacher(t1);
        addTeacher(t2);

        s1.setAge(22);
        s1.setAge(-5);       // rejected, age stays 22
        s1.displayInfo();
        System.out.println(t1);

        // Steps 19 and 16-18: groups (aggregation)
        Student s4 = new Student("Nurlan", 20, 3.8);
        Student s5 = new Student("Saule", 22, 4.0);
        addStudent(s4);
        addStudent(s5);

        UniversityGroup group1 = new UniversityGroup("SE-2601", new Student[]{s1, s2, s3});
        UniversityGroup group2 = new UniversityGroup("SE-2602", new Student[]{s4, s5});
        addGroup(group1);
        addGroup(group2);

        // Step 24: courses (association with Teacher, composition with CourseSchedule)
        Course c1 = new Course("Object-Oriented Programming", 5, t1, "Monday", "09:00", "A-301");
        Course c2 = new Course("Database Systems", 4, t2, "Wednesday", "11:00", "B-205");
        addCourse(c1);
        addCourse(c2);

        // Step 26: GraduateStudent, kept outside the Student array
        graduateStudent = new GraduateStudent("Bakhyt", 25, 3.9, "Traffic prediction with machine learning");

        // Step 34: extensions
        Student s6 = new Student();           // requirement 1: no-argument constructor and setters
        s6.setName("Ruslan");
        s6.setAge(23);
        s6.setGpa(3.2);
        addStudent(s6);

        Teacher t3 = new Teacher("Gulnara", 41, "Computer Science", 780000);   // requirement 2
        addTeacher(t3);

        Course c3 = new Course("Software Design Patterns", 3, t3, "Friday", "14:00", "C-110");  // requirement 3
        addCourse(c3);

        UniversityGroup group3 = new UniversityGroup("SE-2603", new Student[]{s6});            // requirement 4
        addGroup(group3);

        // Step 34 requirement 8: validation demo
        try {
            new UniversityGroup("   ", new Student[]{s1});
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected group: " + e.getMessage());
        }
        try {
            new UniversityGroup("SE-2699", new Student[]{s1, null});
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected group: " + e.getMessage());
        }

        // Steps 27-29: interactive menu
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose an option: ");

            // Step 30: menu operations
            switch (choice) {
                case 1:
                    displayStudents();
                    break;
                case 2:
                    displayTeachers();
                    break;
                case 3:
                    displayCourses();
                    break;
                case 4:
                    displayGroups();
                    break;
                case 5:
                    displayGraduateStudent();
                    break;
                case 6:
                    searchById(readInt(scanner, "Enter ID: "));   // Step 31
                    break;
                case 7:
                    displayGroupAverages();                        // Step 32
                    break;
                case 8:
                    updateStudentGpa(scanner);                     // Step 33
                    break;
                case 9:
                    displayTotals();                               // Step 34, option 9
                    break;
                case 10:
                    displayHighestGpaStudent();                    // Step 34, option 10
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Error: option " + choice + " is not available. Choose from the menu.");
            }
            System.out.println();
        }

        scanner.close();
    }

    // ----- Menu and input helpers -----

    static void printMenu() {
        System.out.println("===== University Management System =====");
        System.out.println("1. Display all students");
        System.out.println("2. Display all teachers");
        System.out.println("3. Display all courses");
        System.out.println("4. Display all groups");
        System.out.println("5. Display graduate student");
        System.out.println("6. Search by ID");
        System.out.println("7. Display average GPA per group");
        System.out.println("8. Update student GPA");
        System.out.println("9. Show total students and teachers");
        System.out.println("10. Show student with highest GPA");
        System.out.println("0. Exit");
    }

    // Rejects non-integer input and asks again
    static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: please enter a whole number.");
            }
        }
    }

    // Accepts "3.8" or "3,8" and asks again on other input
    static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: please enter a number.");
            }
        }
    }

    // ----- Adding to arrays -----

    static void addStudent(Student s) {
        if (studentCount < students.length) {
            students[studentCount++] = s;
        } else {
            System.out.println("Student array is full.");
        }
    }

    static void addTeacher(Teacher t) {
        if (teacherCount < teachers.length) {
            teachers[teacherCount++] = t;
        } else {
            System.out.println("Teacher array is full.");
        }
    }

    static void addCourse(Course c) {
        if (courseCount < courses.length) {
            courses[courseCount++] = c;
        } else {
            System.out.println("Course array is full.");
        }
    }

    static void addGroup(UniversityGroup g) {
        if (groupCount < groups.length) {
            groups[groupCount++] = g;
        } else {
            System.out.println("Group array is full.");
        }
    }

    // ----- Display operations -----

    static void displayStudents() {
        if (studentCount == 0) {
            System.out.println("No students registered.");
            return;
        }
        for (int i = 0; i < studentCount; i++) {
            students[i].displayInfo();
            System.out.println("---");
        }
    }

    static void displayTeachers() {
        if (teacherCount == 0) {
            System.out.println("No teachers registered.");
            return;
        }
        for (int i = 0; i < teacherCount; i++) {
            teachers[i].displayInfo();
            System.out.println("---");
        }
    }

    static void displayCourses() {
        if (courseCount == 0) {
            System.out.println("No courses registered.");
            return;
        }
        for (int i = 0; i < courseCount; i++) {
            courses[i].displayInfo();
            System.out.println("---");
        }
    }

    static void displayGroups() {
        if (groupCount == 0) {
            System.out.println("No groups registered.");
            return;
        }
        for (int i = 0; i < groupCount; i++) {
            groups[i].displayGroupInfo();
            System.out.println("---");
        }
    }

    static void displayGraduateStudent() {
        if (graduateStudent == null) {
            System.out.println("No graduate student registered.");
        } else {
            graduateStudent.displayInfo();
        }
    }

    // Step 31: searches each array separately, so no casting is needed
    static void searchById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                System.out.println("Student found:");
                students[i].displayInfo();
                return;
            }
        }
        for (int i = 0; i < teacherCount; i++) {
            if (teachers[i].getId() == id) {
                System.out.println("Teacher found:");
                teachers[i].displayInfo();
                return;
            }
        }
        if (graduateStudent != null && graduateStudent.getId() == id) {
            System.out.println("Graduate student found:");
            graduateStudent.displayInfo();
            return;
        }
        System.out.println("No person found with ID " + id + ".");
    }

    // Step 32: iterate through groups and call calculateAverageGpa
    // Locale.US keeps the decimal point (3.60) on systems that use a comma
    static void displayGroupAverages() {
        if (groupCount == 0) {
            System.out.println("No groups registered.");
            return;
        }
        for (int i = 0; i < groupCount; i++) {
            System.out.printf(Locale.US, "%s: %.2f%n", groups[i].getGroupName(), groups[i].calculateAverageGpa());
        }
    }

    // Step 33: read ID, find the student, read GPA, call the setter, show the result
    static void updateStudentGpa(Scanner scanner) {
        int id = readInt(scanner, "Enter student ID: ");
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " was not found.");
            return;
        }
        double newGpa = readDouble(scanner, "Enter new GPA: ");
        student.setGpa(newGpa);   // validation lives in Student
        System.out.println("Resulting GPA: " + student.getGpa());
    }

    static Student findStudentById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        if (graduateStudent != null && graduateStudent.getId() == id) {
            return graduateStudent;
        }
        return null;
    }

    // Option 9
    static void displayTotals() {
        int totalStudents = studentCount + (graduateStudent != null ? 1 : 0);
        System.out.println("Total students: " + totalStudents);
        System.out.println("Total teachers: " + teacherCount);
    }

    // Option 10
    static void displayHighestGpaStudent() {
        Student best = null;
        for (int i = 0; i < studentCount; i++) {
            if (best == null || students[i].getGpa() > best.getGpa()) {
                best = students[i];
            }
        }
        if (graduateStudent != null && (best == null || graduateStudent.getGpa() > best.getGpa())) {
            best = graduateStudent;
        }
        if (best == null) {
            System.out.println("No students registered.");
        } else {
            System.out.println("Highest GPA student:");
            best.displayInfo();
        }
    }
}
