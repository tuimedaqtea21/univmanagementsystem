public class Student extends Person {

    private double gpa;   // defaults to 0.0

    public Student() {
        super();          // Person() -> Person("Unknown", 18)
        this.gpa = 0.0;
    }

    public Student(String name, int age, double gpa) {
        super(name, age); // the superclass constructor runs first
        setGpa(gpa);
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (isValidGpa(gpa)) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA: " + gpa + ". Previous GPA kept: " + this.gpa);
        }
    }

    private boolean isValidGpa(double gpa) {
        return gpa >= 0.0 && gpa <= 4.0;   // NaN fails this check, so it is rejected too
    }

    @Override
    public void displayInfo() {
        super.displayInfo();   // superclass information first
        System.out.println("GPA: " + gpa);
    }

    @Override
    public String toString() {
        return super.toString() + ", GPA=" + gpa;
    }
}
