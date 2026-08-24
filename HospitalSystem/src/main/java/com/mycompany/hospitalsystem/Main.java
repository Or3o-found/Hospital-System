/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystem;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            HospitalSystem hospital = new HospitalSystem();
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
    

