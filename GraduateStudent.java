public class GraduateStudent extends Student {

    private String researchTopic = "Not assigned";

    public GraduateStudent() {
        super();   // Student() -> Person()
    }

    public GraduateStudent(String name, int age, double gpa, String researchTopic) {
        super(name, age, gpa);   // Student(...) -> Person(...) -> Object()
        setResearchTopic(researchTopic);
    }

    public String getResearchTopic() {
        return researchTopic;
    }

    public void setResearchTopic(String researchTopic) {
        if (researchTopic != null && !researchTopic.trim().isEmpty()) {
            this.researchTopic = researchTopic.trim();
        } else {
            System.out.println("Invalid research topic. Previous topic kept: " + this.researchTopic);
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();   // inherited Student and Person information
        System.out.println("Research topic: " + researchTopic);
    }

    @Override
    public String toString() {
        return super.toString() + ", researchTopic=" + researchTopic;
    }
}
