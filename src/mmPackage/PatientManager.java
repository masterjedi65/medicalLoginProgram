package mmPackage;
import java.util.ArrayList;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class PatientManager {
private Users currUser;
private ArrayList<Patient> patientList;
private Patient currentViewedPatient;

public PatientManager(Users currUser, ArrayList<Patient> patients) {
	this.currUser = currUser;
	this.patientList = patients;
	
	sortPatientsByID();
	
	if(currUser instanceof Patient) {
		currentViewedPatient = (Patient) currUser;
	}
}



public void changeUser(Users user) {
	this.currUser = user;
	
	if(currUser instanceof Patient) {
		currentViewedPatient = (Patient) currUser;
	}
}



public void printCurrentUser() {
	if(currUser == null) {
		throw new NullPointerException("No user is currently logged in.");
	}
	System.out.println(currUser.toString());
}

public void viewPatientInformation(int patientID) throws Exception{

	if (currUser instanceof Patient) {
		throw new Exception("Cannot look up another patient's information");
	}
	
	int low = 0;
	int high = patientList.size() - 1;
	
	while(low <= high) {
		int mid = (low + high) / 2;
		
		if(patientList.get(mid).getID() == patientID ) {
			currentViewedPatient = patientList.get(mid);
			System.out.println(currentViewedPatient.toString());
			return;
		}else if(patientList.get(mid).getID() < patientID) {
			low = mid + 1;
		}else
		{
			high = mid - 1;
		}
	}
	throw new Exception("Patient not found.");
	}

	public void editCurrentPatient(String field, String newValue) throws Exception{
		
		if(currentViewedPatient == null) {
		throw new Exception("No patient selected");
	}
	switch(field.toLowerCase()) {
	case "id":
	case "username":
		throw new Exception("Cannot edit ID or username");
		
	case "password":
		System.out.println("Password: ");
		currentViewedPatient.setPassword(newValue);
		System.out.println("Password changed to " + newValue);
		break;
		
	case "name":
		currentViewedPatient.setName(newValue);
		System.out.println("Name set to " + newValue);
		break;
		
	case "email":
		currentViewedPatient.setEmail(newValue);
		System.out.println("Email set to " + newValue);
		break;
		
	case "treatment_notes":
		System.out.println("Treatment Notes: ");
		currentViewedPatient.setTreatmentNotes(newValue);
		System.out.println("Notes edited to " + newValue);
		break;
		
		default:
			
			throw new Exception("Invalid field or field name cannot be edited.");
}
	System.out.println("Patient information updated!");
	}
	
	public void sortPatientsByID() {
		for(int i =0; i < patientList.size() - 1;i++) {
			for(int j=0; j < patientList.size() - i - 1; j++) {
				if(patientList.get(j).getID() > (patientList.get(j + 1).getID())) {
					Patient temp = patientList.get(j);
					patientList.set(j, patientList.get(j+1));
					patientList.set(j+1, temp);
				}
			}
		}
	}
	
	public void updatePatientFile(String filename) throws IOException{
		BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
		
		for(Patient p: patientList) {
			bw.write(p.getID() + ", " + p.getUsername() + ", " + p.getPassword() + ", " + p.getName() + ", " + p.getEmail() + ", " + p.getTreatmentNotes());
			bw.newLine();
		}
		bw.close();
	}
	
	public Users getCurrUser() {
	    return currUser;
	}

}
