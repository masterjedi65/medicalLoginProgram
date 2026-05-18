package mmPackage;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Login {
protected File file1;
protected File file2;
ArrayList<Patient> patientList = new ArrayList<>();

public Login(String file1N, String file2N){
	this.file1 = new File(file1N);
	this.file2 = new File(file2N);
}



public PatientManager loggingIn(Scanner scn) throws Exception{
	System.out.println("Please enter in your username:");
	String targetUser = scn.next();
	System.out.println("Please enter in your password:");
	String targetPassword = scn.next();
	
	String line;
	int tempID;
	String tempUser;
	String tempName;
	String tempPassword;
	String tempEmail;
	String tempNotes;
	String tempDepartment;
	String[] data;
	Users loggedUser = null;
	
	// Patient Data: id, user, password, name, email, notes
	// Medical Staff: id, username, password, name, email, department
	try(BufferedReader br1 = new BufferedReader(new FileReader(file1))){ 
		while((line = br1.readLine()) != null) {
		data = line.split(",");
		tempID = Integer.parseInt(data[0]);
		tempUser = data[1];
		tempPassword = data[2];
		tempName = data[3];
		tempEmail = data[4];
		tempNotes = data[5];
		
		Patient p = new Patient(tempID, tempUser, tempPassword, tempName, tempEmail, tempNotes);
		patientList.add(p);
		if(tempUser.equals(targetUser) && tempPassword.equals(targetPassword)) {
		loggedUser = p;
		}
		}
	}catch(IOException e) {
		System.out.println("Error with files");
	}
	try(BufferedReader br2 = new BufferedReader(new FileReader(file2))){
		while((line = br2.readLine()) != null) {
			data = line.split(",");
			tempID = Integer.parseInt(data[0]);
			tempUser = data[1];
			tempPassword = data[2];
			tempEmail = data[3];
			tempName = data[4];
			tempDepartment = data[5];
			if(tempUser.equals(targetUser) && tempPassword.equals(targetPassword)) {
				loggedUser = new MedicalStaff(tempID, tempUser, tempPassword, tempName, tempEmail, tempDepartment);
			}
		}
	}catch(IOException e) {
		System.out.println("Error with MedicalStaff file");
	}
	if(loggedUser != null) {
	return new PatientManager(loggedUser, patientList);
	}
	throw new Exception("Invalid username or password.");
	}
}

