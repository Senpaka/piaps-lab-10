package university;

public class Project {

	private String name;
	private java.time.LocalDate start;
	private java.time.LocalDate end;
	private java.util.Map participations;

	/**
	 * 
	 * @param name
	 * @param start
	 * @param end
	 * @param researcher
	 * @param hours
	 */
	public Project(String name, java.time.LocalDate start, java.time.LocalDate end, ResearchAssociate researcher, int hours) {
		// TODO - implement Project.Project
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this.name;
	}

	/**
	 * 
	 * @param researcher
	 * @param hours
	 */
	public Participation recordParticipation(ResearchAssociate researcher, int hours) {
		// TODO - implement Project.recordParticipation
		throw new UnsupportedOperationException();
	}

	public java.util.List getParticipations() {
		// TODO - implement Project.getParticipations
		throw new UnsupportedOperationException();
	}

}