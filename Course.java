public class Course {

    private String courseName;
    private int credits;
    private Teacher teacher;                 // Association: references a Teacher that exists independently
    private final CourseSchedule schedule;   // Composition: created by this Course and owned exclusively

    public Course(String courseName, int credits, Teacher teacher, String day, String time, String room) {
        if (teacher == null) {
            throw new IllegalArgumentException("A course requires an existing teacher.");
        }
        this.courseName = "Unnamed Course";  // valid defaults, then validated setters
        this.credits = 1;
        this.teacher = teacher;
        setCourseName(courseName);
        setCredits(credits);
        this.schedule = new CourseSchedule(day, time, room);
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName.trim();
        } else {
            System.out.println("Invalid course name. Previous name kept: " + this.courseName);
        }
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits >= 1 && credits <= 10) {
            this.credits = credits;
        } else {
            System.out.println("Invalid credits: " + credits + ". Previous credits kept: " + this.credits);
        }
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        if (teacher != null) {
            this.teacher = teacher;
        } else {
            System.out.println("Teacher must not be null. Previous teacher kept.");
        }
    }

    // Read-only access: there is deliberately no setter for the schedule
    public CourseSchedule getSchedule() {
        return schedule;
    }

    public void displayInfo() {
        System.out.println("Course: " + courseName);
        System.out.println("Credits: " + credits);
        System.out.println("Teacher: " + teacher.getName());
        schedule.displayInfo();
    }
}
