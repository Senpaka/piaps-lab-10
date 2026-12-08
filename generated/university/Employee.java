package university;

public abstract class Employee {

	private String ssNo;
	private String name;
	private String email;

	/**
	 * 
	 * @param ssNo
	 * @param name
	 * @param email
	 */
	protected Employee(String ssNo, String name, String email) {
		// TODO - implement Employee.Employee
		throw new UnsupportedOperationException();
	}

	public String getSsNo() {
		return this.ssNo;
	}

	public String getName() {
		return this.name;
	}

	public String getEmail() {
		return this.email;
	}

}