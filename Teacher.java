public class Teacher extends Person {

    private String department;   // null means "not assigned"
    private double salary;       // defaults to 0.0

    public Teacher() {
        super();                 // department stays null, salary stays 0.0
    }

    public Teacher(String name, int age, String department, double salary) {
        super(name, age);
        setDepartment(department);
        setSalary(salary);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department.trim();
        } else {
            System.out.println("Invalid department. Previous department kept: " + this.department);
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (isValidSalary(salary)) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary: " + salary + ". Previous salary kept: " + this.salary);
        }
    }

    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + (department == null ? "Not assigned" : department));
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString() {
        return super.toString() + ", department=" + department + ", salary=" + salary;
    }
}
