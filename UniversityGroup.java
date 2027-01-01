public class UniversityGroup {

    private final String groupName;
    private final Student[] students;   // Aggregation: holds references to Students that exist independently

    public UniversityGroup(String groupName, Student[] students) {
        if (groupName == null || groupName.trim().isEmpty()) {
            throw new IllegalArgumentException("Group name must not be blank.");
        }
        if (students == null) {
            throw new IllegalArgumentException("Student array must not be null.");
        }
        for (Student s : students) {
            if (s == null) {
                throw new IllegalArgumentException("Student array must not contain null elements.");
            }
        }
        this.groupName = groupName.trim();
        // The clone protects the array structure; the Student objects themselves stay shared
        this.students = students.clone();
    }

    public String getGroupName() {
        return groupName;
    }

    public Student[] getStudents() {
        return students.clone();
    }

    public void displayGroupInfo() {
        System.out.println("Group: " + groupName);
        if (students.length == 0) {
            System.out.println("  (no students)");
        }
        for (Student s : students) {
            System.out.println("  " + s);
        }
    }

    // Uses the public getter rather than the private gpa field
    public double calculateAverageGpa() {
        if (students.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (Student s : students) {
            sum += s.getGpa();
        }
        return sum / students.length;
    }
}
