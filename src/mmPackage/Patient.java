package mmPackage;

public class Patient extends Users{
	private String treatment_notes;
	
	public Patient(int id, String username, String password, String name, String email, String notes){
	super(id, username, name, email, password);
	this.treatment_notes = notes;
}
	public void setTreatmentNotes(String notes) {
		this.treatment_notes = notes;
	}
	
	public String getTreatmentNotes() {
		return treatment_notes;
	}
	
	@Override
	public String toString() {
		return super.toString() + ", Treatment Notes: " + treatment_notes;
	}
}