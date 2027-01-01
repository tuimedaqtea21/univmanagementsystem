public class CourseSchedule {

    private String day;
    private String time;
    private String room;

    public CourseSchedule(String day, String time, String room) {
        // Valid defaults first, then validated setters
        this.day = "Monday";
        this.time = "09:00";
        this.room = "TBA";
        setDay(day);
        setTime(time);
        setRoom(room);
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        if (isValidText(day)) {
            this.day = day.trim();
        } else {
            System.out.println("Invalid day. Previous day kept: " + this.day);
        }
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        if (isValidText(time)) {
            this.time = time.trim();
        } else {
            System.out.println("Invalid time. Previous time kept: " + this.time);
        }
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        if (isValidText(room)) {
            this.room = room.trim();
        } else {
            System.out.println("Invalid room. Previous room kept: " + this.room);
        }
    }

    private boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty();
    }

    public void displayInfo() {
        System.out.println("Schedule: " + day + ", " + time + ", room " + room);
    }
}
