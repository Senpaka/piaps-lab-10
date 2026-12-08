package university;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class University {
    private String name;
    private List<Faculty> faculties;
    private Map<String, Employee> employees;
    private Map<String, Project> projects;
    private Map<Integer, Course> courses;

    public University(String name, List<Faculty> faculties, List<Employee> employees, List<Project> projects, List<Course> courses) {
        if (faculties.isEmpty()) {
            throw new IllegalArgumentException("The university needs at least one faculty.");
        }
        this.name = name;
        this.faculties = List.copyOf(faculties);
        this.employees = new LinkedHashMap<>();
        for (Employee employee : employees) {
            if (this.employees.putIfAbsent(employee.getSsNo(), employee) != null) {
                throw new IllegalArgumentException("Duplicate employee code.");
            }
        }
        for (Faculty faculty : faculties) {
            if (!employees.contains(faculty.getDean())) {
                throw new IllegalArgumentException("The dean must be a university employee.");
            }
        }
        this.projects = new LinkedHashMap<>();
        for (Project project : projects) {
            if (this.projects.putIfAbsent(project.getName(), project) != null) {
                throw new IllegalArgumentException("Duplicate project name.");
            }
        }
        this.courses = new LinkedHashMap<>();
        for (Course course : courses) {
            if (this.courses.putIfAbsent(course.getId(), course) != null) {
                throw new IllegalArgumentException("Duplicate course ID.");
            }
        }
    }

    public int employeeCount() {
        return employees.size();
    }

    public void attachResearcher(String ssNo, String instituteName) {
        if (!(employees.get(ssNo) instanceof ResearchAssociate researcher)) {
            throw new IllegalArgumentException("Research employee not found.");
        }
        List<Institute> matches = faculties.stream()
            .flatMap(faculty -> faculty.getInstitutes().stream())
            .filter(institute -> institute.getName().equalsIgnoreCase(instituteName))
            .toList();
        if (matches.size() != 1) {
            throw new IllegalArgumentException("Department name is unknown or ambiguous.");
        }
        researcher.attachTo(matches.getFirst());
    }

    public Participation recordParticipation(String ssNo, String projectName, int hours) {
        if (!(employees.get(ssNo) instanceof ResearchAssociate researcher)) {
            throw new IllegalArgumentException("Research employee not found.");
        }
        Project project = projects.get(projectName);
        if (project == null) {
            throw new IllegalArgumentException("Project not found.");
        }
        return project.recordParticipation(researcher, hours);
    }

    public void assignCourse(String ssNo, int courseId) {
        if (!(employees.get(ssNo) instanceof Lecturer lecturer)) {
            throw new IllegalArgumentException("Lecturer not found.");
        }
        Course course = courses.get(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found.");
        }
        lecturer.assignCourse(course);
    }

    public String summary() {
        StringBuilder result = new StringBuilder(name)
            .append(" | Employees: ").append(employeeCount()).append('\n');
        for (Employee employee : employees.values()) {
            if (employee instanceof ResearchAssociate researcher) {
                result.append(employee.getSsNo()).append(" ").append(employee.getName())
                    .append(" | Departments: ")
                    .append(researcher.getInstitutes().stream().map(Institute::getName).toList())
                    .append('\n');
            }
            if (employee instanceof Lecturer lecturer) {
                result.append("  Courses: ")
                    .append(lecturer.getCourses().stream().map(Course::getName).toList())
                    .append('\n');
            }
        }
        for (Project project : projects.values()) {
            for (Participation participation : project.getParticipations()) {
                result.append(project.getName()).append(" | ")
                    .append(participation.getResearcher().getName()).append(": ")
                    .append(participation.getHours()).append(" h\n");
            }
        }
        return result.toString();
    }
}
