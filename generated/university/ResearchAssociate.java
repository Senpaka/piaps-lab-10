package university;

public class ResearchAssociate extends Employee {

	private String fieldOfStudy;
	private java.util.Set institutes;

	/**
	 * 
	 * @param ssNo
	 * @param name
	 * @param email
	 * @param fieldOfStudy
	 * @param institute
	 */
	public ResearchAssociate(String ssNo, String name, String email, String fieldOfStudy, Institute institute) {
		// TODO - implement ResearchAssociate.ResearchAssociate
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param institute
	 */
	public void attachTo(Institute institute) {
		// TODO - implement ResearchAssociate.attachTo
		throw new UnsupportedOperationException();
	}

	public java.util.Set getInstitutes() {
		return this.institutes;
	}

}