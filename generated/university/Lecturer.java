package university;

public class Lecturer extends ResearchAssociate {

	private java.util.Set courses;

	/**
	 * 
	 * @param ssNo
	 * @param name
	 * @param email
	 * @param fieldOfStudy
	 * @param institute
	 * @param course
	 */
	public Lecturer(String ssNo, String name, String email, String fieldOfStudy, Institute institute, Course course) {
		// TODO - implement Lecturer.Lecturer
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param course
	 */
	public void assignCourse(Course course) {
		// TODO - implement Lecturer.assignCourse
		throw new UnsupportedOperationException();
	}

	public java.util.Set getCourses() {
		return this.courses;
	}

}