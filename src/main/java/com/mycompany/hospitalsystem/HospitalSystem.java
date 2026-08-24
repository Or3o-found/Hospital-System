/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * to change this license
 */

package com.mycompany.hospitalsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class HospitalSystem {
    private final ArrayList<PatientInformation> patients;
    private final String[] beds;

//Constructer of the hospital System
public HospitalSystem() {
    patients = new ArrayList<>();
    beds = new String[20];
    for (int i = 0; i < beds.length; i++) {
    beds[i] = "";
    }
}

//Registretion of the patient's ID
public boolean registerPatients(PatientInformation patient) {
    if (searchPatients(patient.getpatientID()) != null) {
        System.out.println("Patient ID already exists in the system.");
        return false;
}
        patients.add(patient);
        System.out.println("Patient's registration is successfully complete.");
        return true;
}
public PatientInformation searchPatients(String patientID) {
    for (PatientInformation patient : patients) {
    if (patient.getpatientID().equals(patientID)) {
                return patient;
    }
}
    return null;
}

//Deletion of the patient's ID and information
public boolean deletePatients(String patientID) {
    PatientInformation patient = searchPatients(patientID);   
    if (patient == null) {
        System.out.println("Patient not found.");
        return false;
}
/*Using an instanceof keyword for the Inpatient code have a return value*/
if (patient instanceof Inpatient inpatient) {
    if (!inpatient.getbedNumber().equals("")) {
                releaseBeds(inpatient.getbedNumber());
    }
}
    patients.remove(patient);
    System.out.println("Patient deleted successfully.");
    return true;
}
//Updating the exsiting patient's Information
public boolean updatePatients(String patientID, String patientfirstName, String patientlastName, int patientAge, String patientGender, String patientmedicalCondition) {
    PatientInformation patient = searchPatients(patientID);
    if (patient == null) {
        System.out.println("Patient not found.");
        return false;
}
        patient.setpatientfirstName(patientfirstName);
        patient.setpatientlastName(patientlastName);
        patient.setpatientAge(patientAge);
        patient.setpatientGender(patientGender);
        patient.setpatientmedicalCondition(patientmedicalCondition);
        System.out.println("Patient information updated successfully.");
        return true;
    }
//Displaying all the registered patients
public void displayAllPatients() {
    if (patients.isEmpty()) {
        System.out.println("No patients registered on the system.");
        return;
        }
//For loop to display the patient's details
        for (PatientInformation patient : patients) {
        patient.displayDetails();
        }
}
//Bed Management
public boolean allocateBeds(String patientID) {
    PatientInformation patient = searchPatients(patientID);
    if (patient == null) {
        System.out.println("Patient not found.");
        return false;
}
//If statement to check if the patinet is an inpatient
if (patient.getcategory() != PatientCategory.INPATIENT) {
        System.out.println("Only inpatients can be allocated a bed.");
        return false;
}
    Inpatient inpatient;
if (patient instanceof Inpatient inpatient1) {
    inpatient = inpatient1;
} else {
    inpatient = new Inpatient(
                    patient.getpatientID(),
                    patient.getpatientfirstName(),
                    patient.getpatientlastName(),
                    patient.getpatientAge(),
                    patient.getpatientGender(),
                    patient.getpatientmedicalCondition(), 
                    patient.getcategory(), 
                    "Ward 1", "");
    patients.remove(patient);
    patients.add(inpatient);
}
//Checking if patient already has a bed
    if (!inpatient.getbedNumber().equals("")) {
        System.out.println("Patient already received a bed.");
        return false;
}

//Looking for available beds
    for (int i = 0; i < beds.length; i++) {
        if (beds[i].equals("")) {
            String bedNumber = String.format("B%02d", i + 1);
            beds[i] = patientID;
            inpatient.setwardNumber("Ward 1");
            inpatient.setbedNumber(bedNumber);
            System.out.println("Bed " + bedNumber + " allocated successfully.");
                return true;
    }
}
    System.out.println("No beds are available.");
    return false;
}

//Releasing hospital beds
public boolean releaseBeds(String bedNumber) {
    for (int i = 0; i < beds.length; i++) {
        String currentBed = String.format("B%02d", i + 1);
    if (currentBed.equalsIgnoreCase(bedNumber)) {
    if (beds[i].equals("")) {
        System.out.println("Bed is already available.");
        return false;
}
    String patientID = beds[i];
    PatientInformation patient = searchPatients(patientID);
//Removing the bed details from the patient
    if (patient instanceof Inpatient inpatient) {
        inpatient.setbedNumber("");
        inpatient.setwardNumber("");
                }
        beds[i] = "";
        System.out.println("Bed " + bedNumber + " released successfully.");

                return true;
    }
}
        System.out.println("Bed does not exist.");
        return false;
}

//Displaying the ward layout
public void displayWardLayout() {
    System.out.println("\n====Ward Layout====");
        for (int i = 0; i < beds.length; i++) {
        String bedNumber = String.format("B%02d", i + 1);
//Checking whether the bed is available
    if (beds[i].equals("")) {
        System.out.print("[" + bedNumber + " Available] ");
} else {
        System.out.print("[" + bedNumber + " Occupied] ");
}
    if ((i + 1) % 5 == 0) {
        System.out.println();
        }
    }
}
//Displaying all the available beds
public void displayAvailableBeds() {
    System.out.println("\n==========Available Beds for Patients==========");
        boolean found = false;
        for (int i = 0; i < beds.length; i++) {
    if (beds[i].equals("")) {
        String bedNumber = String.format("B%02d", i + 1);
    System.out.println(bedNumber);
        found = true;
    }
}
    if (!found) {
        System.out.println("No available beds.");
    }
}

//Displaying all the occupied beds
public void displayOccupiedBeds() {
    System.out.println("\n==========Occupied Beds by Patients==========");
        boolean found = false;
        for (int i = 0; i < beds.length; i++) {
    if (!beds[i].equals("")) {
        String bedNumber = String.format("B%02d", i + 1);
    System.out.println(bedNumber + " - Patient ID: " + beds[i]);
        found = true;
    }
}
    if (!found) {
        System.out.println("No occupied beds.");
    }
}
//Reports
public int getTotalPatients() {
    return patients.size();
}
public int getOccupiedBeds() {
    int count = 0;
        for (String bed : beds) {
            if (!bed.equals("")) {
                count++;
            }
        }
    return count;
}
public int getAvailableBeds() {
    return beds.length - getOccupiedBeds();
}
public double getOccupancyPercentage() {
    return (getOccupiedBeds() / 20.0) * 100;
}
//Generating a complete hospital report
public void generateReport() {
    System.out.println("\n========== WARD REPORT ==========");
    System.out.println("Total Registered Patients: " + getTotalPatients());
    System.out.println("Total Occupied Beds: " + getOccupiedBeds());
    System.out.println("Total Available Beds: " + getAvailableBeds());
    System.out.println("Ward Occupancy: " + getOccupancyPercentage() + "%");
    
    System.out.println("\n--- Registered Patients ---");
        displayAllPatients();
    System.out.println("\n--- Available Beds ---");
        displayAvailableBeds();
    System.out.println("\n--- Occupied Beds ---");
        displayOccupiedBeds();
    }

//Sorting the patients out by surname or patientID
public void sortBySurname() {
    Collections.sort(patients, (PatientInformation p1, PatientInformation p2) -> p1.getpatientlastName().compareToIgnoreCase(p2.getpatientlastName()));
    System.out.println("Patients sorted by surname.");
}
public void sortByPatientID() {
    Collections.sort(patients, (PatientInformation p1, PatientInformation p2) -> p1.getpatientID().compareToIgnoreCase( p2.getpatientID()));
    System.out.println("Patients sorted by Patient ID.");
}
//Main method
public static void main(String[] args) {
    HospitalSystem hospital = new HospitalSystem();
    System.out.println("Hospital System Started");
        try (Scanner input = new Scanner(System.in)) {
            int choice;
            do {
                //Displaying the main menu
                System.out.println("\n======MEDICARE HOSPITAL SYSTEM======");
                System.out.println("1. Register Patient");
                System.out.println("2. Search Patient");
                System.out.println("3. Update Patient");
                System.out.println("4. Delete Patient");
                System.out.println("5. Display All Patients");
                System.out.println("6. Allocate Bed");
                System.out.println("7. Release Bed");
                System.out.println("8. Display Ward Layout");
                System.out.println("9. Display Available Beds");
                System.out.println("10. Display Occupied Beds");
                System.out.println("11. Generate Ward Report");
                System.out.println("12. Sort Patients by Surname");
                System.out.println("13. Sort Patients by Patient ID");
                System.out.println("0. Exit");
                
                System.out.print("Enter your choice: ");
                
                choice = input.nextInt();
                
                input.nextLine();
//Registertion of the Patients
                switch (choice) {
                    case 1 -> {
                        System.out.println("\n--- Register Patient ---");
                        System.out.print("Enter Patient ID: ");
                        String patientID = input.nextLine();
                        System.out.print("Enter patient's First Name: ");
                        String firstName = input.nextLine();
                        System.out.print("Enter the patient's Last Name: ");
                        String lastName = input.nextLine();
                        System.out.print("Enter patient's Age: ");
                        int age = input.nextInt();
                        input.nextLine();
                        System.out.print("Enter patient's Gender: ");
                        String gender = input.nextLine();
                        System.out.print("Enter patient's Medical Condition: ");
                        String condition = input.nextLine();
//Displaying the patient category options
System.out.println("\nSelect Patient Category:");
System.out.println("1. Inpatient");
System.out.println("2. Outpatient");
System.out.println("3. Emergency");
System.out.print("Enter category: ");
int categoryChoice = input.nextInt();
input.nextLine();
PatientCategory category;
switch (categoryChoice) {
    case 1 -> category = PatientCategory.INPATIENT;
    case 2 -> category = PatientCategory.OUTPATIENT;
    case 3 -> category = PatientCategory.EMERGENCY;
    default -> {
        System.out.println("Invalid category.");
        continue;
    }
}
PatientInformation patient;
if (category == PatientCategory.INPATIENT) {
    
    patient = new Inpatient(patientID, firstName, lastName, age, gender, condition, category, "Ward 1", "");
} else {
    patient = new PatientInformation(patientID, firstName, lastName, age, gender,condition, category);
}
hospital.registerPatients(patient);
                    }
                   case 2 ->                         {
                            System.out.print("Enter Patient ID to search: ");
                            String patientID = input.nextLine();
                            PatientInformation patient = hospital.searchPatients(patientID);
                            if (patient != null) {
                                System.out.println("\nPatient found:");
                                patient.displayDetails();
                            } else {
                                System.out.println("Patient not found.");
                            }                                                  }
                    case 3 ->                         {
                            System.out.println("\n---Updating the Patient's Information---");
                            System.out.print("Enter Patient ID: ");
                            String patientID = input.nextLine();
                            PatientInformation patient = hospital.searchPatients(patientID);
                            if (patient == null) {
                                System.out.println("Patient not found.");
                            } else {
                                System.out.print("Enter new First Name: ");
                                String firstName = input.nextLine();
                                System.out.print("Enter new Last Name: ");
                                String lastName = input.nextLine();
                                System.out.print("Enter new Age: ");
                                int age = input.nextInt();
                                input.nextLine();
                                System.out.print("Enter new Gender: ");
                                String gender = input.nextLine();
                                System.out.print("Enter new Medical Condition: ");
                                String condition = input.nextLine();
                                boolean updated = hospital.updatePatients(patientID, firstName,lastName, age, gender, condition);
                                if (updated) {
                                    System.out.println("Patient updated successfully.");
                                } else {
                                    System.out.println("Patient could not be updated.");
                                }
                            }                                                  }
                    case 4 ->                         {
                            System.out.print("Enter Patient ID to delete: ");
                            String patientID = input.nextLine();
                            boolean deleted = hospital.deletePatients(patientID);
                            if (deleted) {
                                System.out.println("Patient deleted successfully.");
                            } else {
                                System.out.println("Patient not found.");
                            }                                                  }
                    case 5 -> hospital.displayAllPatients();
                    case 6 ->                         {
                            System.out.print("Enter Patient ID: ");
                            String patientID = input.nextLine();
                            hospital.allocateBeds(patientID);
                        }
                    case 7 -> {
                        System.out.print("Enter Bed Number to release: ");
                        String bedNumber = input.nextLine();
                        hospital.releaseBeds(bedNumber);
                    }
                    case 8 -> hospital.displayWardLayout();
                    case 9 -> hospital.displayAvailableBeds();
                    case 10 -> hospital.displayOccupiedBeds();
                    case 11 -> hospital.generateReport();
                    case 12 -> {
                        hospital.sortBySurname();
                        hospital.displayAllPatients();
                    }
                    case 13 -> {
                        hospital.sortByPatientID();
                        hospital.displayAllPatients();
                    }
                    case 0 -> System.out.println("Thank you for using Medicare Hospital System.");
                    default -> System.out.println("Invalid choice. Please try again.");
                }
} while (choice != 0);
    input.close();
        }
    }
}
    



