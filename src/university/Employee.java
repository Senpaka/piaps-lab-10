package university;

public abstract class Employee {
    private String ssNo;
    private String name;
    private String email;

    protected Employee(String ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
    }

    public String getSsNo() {
        return ssNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
