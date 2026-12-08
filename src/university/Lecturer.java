package university;

import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.Objects;

public final class Lecturer extends ResearchAssociate {
    private Set<Course> courses;

    public Lecturer(String ssNo, String name, String email, String fieldOfStudy, Institute institute, Course course) {
        super(ssNo, name, email, fieldOfStudy, institute);
        courses = new LinkedHashSet<>();
        assignCourse(course);
    }

    public void assignCourse(Course course) {
        courses.add(Objects.requireNonNull(course));
    }

    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }
}
