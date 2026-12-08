package university;

import java.util.List;
import java.util.Objects;

public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes;

    public Faculty(String name, Employee dean, List<Institute> institutes) {
        if (institutes.isEmpty()) {
            throw new IllegalArgumentException("A faculty needs at least one department.");
        }
        this.name = name;
        this.dean = Objects.requireNonNull(dean);
        this.institutes = List.copyOf(institutes);
    }

    public Employee getDean() {
        return dean;
    }

    public List<Institute> getInstitutes() {
        return institutes;
    }
}
