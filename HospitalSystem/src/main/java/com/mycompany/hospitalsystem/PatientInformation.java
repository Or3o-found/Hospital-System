/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystem;

/**
 *
 * @author Student
 */

//Details of the Patient's Information(Patient Management)
public class PatientInformation {
 private final String patientID;
 private String patientfirstName;
 private String patientlastName;
 private int patientAge;
 private String patientGender;
 private String patientmedicalCondition;
 private PatientCategory category;
 
//Constructor used to create a new patient by also storing information of the patient
public PatientInformation(String patientID,String patientfirstName, String patientlastName, int patientAge, String patientGender, String patientmedicalCondition, PatientCategory category ){
    this.patientID = patientID;
    this.patientfirstName = patientfirstName;
    this.patientlastName = patientlastName;
    this.patientAge = patientAge;
    this.patientGender = patientGender;
    this.patientmedicalCondition = patientmedicalCondition;
    this.category = category;
}

//Returns of the patient's information
public String getpatientID(){
    return patientID;
}
public String getpatientfirstName(){
    return patientfirstName;
}
public String getpatientlastName(){
    return patientlastName;
}
public int getpatientAge(){
        return patientAge;
}
public String getpatientGender(){
    return patientGender;
}
public String getpatientmedicalCondition(){
    return patientmedicalCondition;
}
public PatientCategory getcategory(){
    return category;
}

//Changes of the patient's information
public void setpatientfirstName(String patientfirstName){
    this.patientfirstName = patientfirstName;
}
public void setpatientlastName(String patientlastName){
    this.patientlastName = patientlastName;
}
public void setpatientAge(int patientAge){
    this.patientAge = patientAge;
}
public void setpatientGender(String patientGender){
    this.patientGender = patientGender;
}
public void setpatientmedicalCondition(String patientmedicalCondition){
    this.patientmedicalCondition = patientmedicalCondition;
}
public void setcategory(PatientCategory category){
    this.category = category;
}

//Displaying all the patient's information
public void displayPatientDetails(){
    System.out.println("/n======Patient's Information======");
    System.out.println("Patient ID: " +patientID);
    System.out.println("Patient's First Name: " +patientfirstName);
    System.out.println("Patient's Last Name: " +patientlastName);
    System.out.println("Patient's Age: " +patientAge);
    System.out.println("Patient's Gender: " +patientGender);
    System.out.println("Patient's Medical Condition: " +patientmedicalCondition);
    System.out.println("Category of the patient: " +category);
}

    void displayDetails() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}



