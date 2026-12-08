package university;

import java.io.PrintStream;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class UniversityConsole {
    private final University university;
    private final Scanner input;
    private final PrintStream output;

    public UniversityConsole(University university, Scanner input, PrintStream output) {
        this.university = university;
        this.input = input;
        this.output = output;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new UniversityConsole(demoUniversity(), input, System.out).run();
        }
    }

    public void run() {
        output.println("University Information System");
        output.println("1 Attach researcher to department | 2 Record project hours");
        output.println("3 Assign course to lecturer        | 4 View summary | 0 Exit");
        while (input.hasNextLine()) {
            String command = input.nextLine().strip();
            if (command.equals("0")) {
                return;
            }
            try {
                switch (command) {
                    case "1" -> {
                        university.attachResearcher(read("Employee code"), read("Department"));
                        output.println("Department attachment saved.");
                    }
                    case "2" -> recordProjectHours();
                    case "3" -> {
                        university.assignCourse(read("Lecturer code"), readNumber("Course ID"));
                        output.println("Course assignment saved.");
                    }
                    case "4" -> output.print(university.summary());
                    default -> output.println("Choose 1, 2, 3, 4 or 0.");
                }
            } catch (IllegalArgumentException ex) {
                output.println("Error: " + ex.getMessage());
            }
        }
    }

    public void recordProjectHours() {
        String ssNo = read("Employee code");
        String projectName = read("Project");
        int hours = readNumber("Project hours");
        Participation participation = university.recordParticipation(ssNo, projectName, hours);
        output.println("Project participation saved: " + participation.getHours() + " h.");
    }

    private String read(String label) {
        output.print(label + ": ");
        if (!input.hasNextLine()) {
            output.println();
            throw new IllegalArgumentException("Input ended before the operation was completed.");
        }
        return input.nextLine().strip();
    }

    private int readNumber(String label) {
        String text = read(label);
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
    }

    private static University demoUniversity() {
        Institute software = new Institute("Software", "1 University Street");
        Institute mathematics = new Institute("Mathematics", "2 University Street");
        Course modeling = new Course(101, "UML Modeling", 4);
        Course algorithms = new Course(102, "Algorithms", 3);
        Lecturer anna = new Lecturer("R001", "Anna Petrova", "anna@example.test",
            "Software engineering", software, modeling);
        Lecturer lena = new Lecturer("R003", "Elena Volkova", "elena@example.test",
            "Discrete mathematics", mathematics, algorithms);
        ResearchAssociate ivan = new ResearchAssociate("R002", "Ivan Sokolov",
            "ivan@example.test", "Computational methods", mathematics);
        Faculty computing = new Faculty("Computer Science", anna, List.of(software));
        Faculty sciences = new Faculty("Natural Sciences", lena, List.of(mathematics));
        Project atlas = new Project("Atlas", LocalDate.of(2026, 9, 1),
            LocalDate.of(2027, 8, 31), anna, 12);
        return new University("Example University", List.of(computing, sciences),
            List.of(anna, ivan, lena), List.of(atlas), List.of(modeling, algorithms));
    }
}
