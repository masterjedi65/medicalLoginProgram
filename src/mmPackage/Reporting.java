package mmPackage;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Reporting {
ArrayList<Patient> patientList = new ArrayList<>();
Users currUser;

public Reporting(ArrayList<Patient> patientList, Users currUser) {
	this.patientList = patientList;
	this.currUser = currUser;
}

public void printingReport(Scanner scn) throws Exception {
	System.out.println("Please enter the file name you would like to print to: ");
	String file = scn.next();
	String choice;
	try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))){
		System.out.println("Please enter your choice of sorting:");
		System.out.println("[1] - Sort Patients by Name");
		System.out.println("[2] - Sort Patients by ID");
		System.out.println("[3] - Sort Patients by Email");
		choice = scn.next();
		
		switch(choice) {
		case "1":
			sortPatientsByName();
			printPatients(bw);
			break;
		case "2":
			sortPatientsByID();
			printPatients(bw);

			break;
		case "3":
			sortPatientsByEmail();
			printPatients(bw);
			break;
		}

	}catch(IOException e) {
		System.out.println("Error outputting file");
	}
}

public void sortPatientsByName() {
	for(int i =0; i < patientList.size() - 1;i++) {
		for(int j=0; j < patientList.size() - i - 1; j++) {
			if((patientList.get(j).getName().compareTo(patientList.get(j + 1).getName())) > 0 ){
				Patient temp = patientList.get(j);
				patientList.set(j, patientList.get(j+1));
				patientList.set(j+1, temp);
			}
		}
	}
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

public void sortPatientsByEmail() {
	for(int i =0; i < patientList.size() - 1;i++) {
		for(int j=0; j < patientList.size() - i - 1; j++) {
			if((patientList.get(j).getEmail().compareTo(patientList.get(j + 1).getEmail())) > 0 ){
				Patient temp = patientList.get(j);
				patientList.set(j, patientList.get(j+1));
				patientList.set(j+1, temp);
			}
		}
	}
}

public void currentUser() {
	if(currUser instanceof MedicalStaff || currUser instanceof Patient)
	System.out.println(currUser.toString());
}

public void printPatients(BufferedWriter bw) throws Exception {
	for(Patient p : patientList) {
		bw.write(p.toString());
		bw.newLine();
	}
}
}
