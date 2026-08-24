/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystem;

/**
 *
 * @author Student
 */
public class Inpatient extends PatientInformation {
    //Extra information for the an Inpatient
    private String wardNumber;
    private String bedNumber;
    
//Constructer of the Inpatient
    public Inpatient(String patientID, String patientfirstName, String patientlastName, int patientAge, String patientGender, String patientmedicalCondition, PatientCategory category, String wardNumber, String bedNumber){
//Creating a superclass for the Inpatient
       super(patientID, patientfirstName, patientlastName, patientAge, patientGender, patientmedicalCondition, category);
       this.wardNumber = wardNumber;
       this.bedNumber = bedNumber;
    }
    
//Returns of the patient's ward number and bed number information
    public String getwardNumber(){
        return wardNumber;
}
    public String getbedNumber(){
        return bedNumber;
}

//Changes of the patient's ward number and bed number information
    public void setwardNumber(String wardNumber){
        this.wardNumber = wardNumber;
}
    public void setbedNumber(String bedNumber){
        this.bedNumber = bedNumber;
}
//Overriding the displayDetails() methods from the patient
    @Override
    public void displayPatientDetails(){
       super.displayPatientDetails();
       System.out.println("Ward Number of the patient: " +wardNumber);
       System.out.println("Bed Number of the patient: " +bedNumber);
    }   
}


