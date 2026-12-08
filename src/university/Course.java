package university;

public class Course {
    private int id;
    private String name;
    private float weeklyHours;

    public Course(int id, String name, float weeklyHours) {
        if (id <= 0 || !Float.isFinite(weeklyHours) || weeklyHours <= 0) {
            throw new IllegalArgumentException("Invalid course ID or weekly hours.");
        }
        this.id = id;
        this.name = name;
        this.weeklyHours = weeklyHours;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
