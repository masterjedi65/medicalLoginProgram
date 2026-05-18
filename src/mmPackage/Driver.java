package mmPackage;
import java.util.Scanner;
public class Driver {

	public static void main(String[] args) {
		
		Scanner scn = new Scanner(System.in);
		
		Login login = new Login("patient.csv", "medicalstaff.csv");
		PatientManager manager = null;

		boolean loggedIn = false;
		while(!loggedIn) {
		try {
			manager = login.loggingIn(scn);
			loggedIn = true;
			System.out.println("\nSuccessful Login!\n");
		}catch(Exception e) {
			System.out.println("Login failed: " + e.getMessage());
			System.out.println("Try again.");
		}
	}
		boolean running = true;
		
		while(running) {
			System.out.println("\n=========MENU=========");
			System.out.println("1. View Current User");
			System.out.println("2. View Patient (by ID) [Medical Staff Only]");
			System.out.println("3. Edit Current Patient");
			System.out.println("4. Print Report");
			System.out.println("5. Exit");
			System.out.print("Choose: ");
			
			String choice = scn.next();
			
			switch(choice)
			{
				case "1":
					manager.printCurrentUser();
					break;
					
				case "2":
					System.out.println("Enter Patient ID: ");
					int id = Integer.parseInt(scn.next());
					try {
						manager.viewPatientInformation(id);
					}catch(Exception e) {
						System.out.println(e.getMessage());
					}
					break;
					
				case "3":
					System.out.println("Fields to edit (name, email, password, treatment_notes): ");
					String field = scn.next();
					scn.nextLine();
					String value = scn.nextLine();
					
					try {
						manager.editCurrentPatient(field, value);
					}catch(Exception e) {
						System.out.println(e.getMessage());
					}
					
					break;
					
				case "4":	
					
					try {
					Reporting report = new Reporting(login.patientList, manager.getCurrUser());
					report.printingReport(scn);
					}catch(Exception e) {
					System.out.println(e.getMessage());
				}
					break;
					
				case "5":
					running = false;
					break;
					
					default:
						System.out.println("Invalid option.");
			}
		}
		try {
		manager.updatePatientFile("patient.csv");
		}catch(Exception e) {
			System.out.println("Error saving file: " + e.getMessage());
		}
		System.out.println("Data saved! Goodbye :)");
		scn.close();
}
}
