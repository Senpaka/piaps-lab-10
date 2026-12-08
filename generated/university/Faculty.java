package university;

public class Faculty {

	private String name;
	private Employee dean;
	private java.util.List institutes;

	/**
	 * 
	 * @param name
	 * @param dean
	 * @param institutes
	 */
	public Faculty(String name, Employee dean, java.util.List institutes) {
		// TODO - implement Faculty.Faculty
		throw new UnsupportedOperationException();
	}

	public Employee getDean() {
		return this.dean;
	}

	public java.util.List getInstitutes() {
		return this.institutes;
	}

}