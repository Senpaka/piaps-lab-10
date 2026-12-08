package university;

import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Objects;

public final class Project {
    private String name;
    private LocalDate start;
    private LocalDate end;
    private Map<ResearchAssociate, Participation> participations;

    public Project(String name, LocalDate start, LocalDate end, ResearchAssociate researcher, int hours) {
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("Project end date precedes its start date.");
        }
        this.name = name;
        this.start = start;
        this.end = end;
        participations = new LinkedHashMap<>();
        recordParticipation(researcher, hours);
    }

    public String getName() {
        return name;
    }

    public Participation recordParticipation(ResearchAssociate researcher, int hours) {
        Objects.requireNonNull(researcher);
        if (hours <= 0) {
            throw new IllegalArgumentException("Project hours must be positive.");
        }
        Participation participation = new Participation(researcher, this, hours);
        participations.put(researcher, participation);
        return participation;
    }

    public List<Participation> getParticipations() {
        return List.copyOf(participations.values());
    }
}
