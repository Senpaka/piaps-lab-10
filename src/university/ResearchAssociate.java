package university;

import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.Objects;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private Set<Institute> institutes;

    public ResearchAssociate(String ssNo, String name, String email, String fieldOfStudy, Institute institute) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
        institutes = new LinkedHashSet<>();
        attachTo(institute);
    }

    public final void attachTo(Institute institute) {
        institutes.add(Objects.requireNonNull(institute));
    }

    public Set<Institute> getInstitutes() {
        return Collections.unmodifiableSet(institutes);
    }
}
