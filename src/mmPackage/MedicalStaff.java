package mmPackage;

public class MedicalStaff extends Users{
	private String department;
	
	public MedicalStaff(int id, String username, String password, String name, String email, String dept){
		super(id, username, name, email, password);
		this.department = dept;
	}
	
	public void setDepartment(String dept) {
		this.department = dept;
	}
	
	public String getDepartment() {
		return department;
	}
	@Override
	public String toString() {
		return super.toString() + ", Department: " + department;
	}
}

