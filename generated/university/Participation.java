package university;

public class Participation {

	private ResearchAssociate researcher;
	private Project project;
	private int hours;

	/**
	 * 
	 * @param researcher
	 * @param project
	 * @param hours
	 */
	Participation(ResearchAssociate researcher, Project project, int hours) {
		// TODO - implement Participation.Participation
		throw new UnsupportedOperationException();
	}

	public ResearchAssociate getResearcher() {
		return this.researcher;
	}

	public Project getProject() {
		return this.project;
	}

	public int getHours() {
		return this.hours;
	}

}