/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospitalsystem;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class HospitalSystemTest {
@Test
public void testRegisterPatients() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient = new PatientInformation(
        "P001",
        "James",
        "Waltens",
        25,
        "Male",
        "Flu",
        PatientCategory.OUTPATIENT);
    assertTrue(hospital.registerPatients(patient));
}
@Test
public void testSearchPatients() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient = new PatientInformation(
        "P002",
        "Rosemary",
        "Jones",
        30,
        "Female",
        "Headache",
        PatientCategory.OUTPATIENT);
    hospital.registerPatients(patient);
    PatientInformation result = hospital.searchPatients("P002");
    assertNotNull(result);
    assertEquals("Rosemary", result.getpatientfirstName());
}
@Test
public void testUpdatePatients() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient = new PatientInformation(
        "P003",
        "John",
        "Smith",
        25,
        "Male",
        "Flu",
        PatientCategory.OUTPATIENT);
    hospital.registerPatients(patient);
boolean result = hospital.updatePatients(
        "P003",
        "Peter",
        "Smith",
        26,
        "Male",
        "Cold");
    assertTrue(result);
    PatientInformation updated = hospital.searchPatients("P003");
    assertEquals("Peter", updated.getpatientfirstName());
    assertEquals(26, updated.getpatientAge());
}
@Test
public void testDeletePatients() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient = new PatientInformation(
        "P004",
        "Sarah",
        "Brown",
        22,
        "Female",
        "Flu",
    PatientCategory.OUTPATIENT);
    hospital.registerPatients(patient);
    assertTrue(hospital.deletePatients("P004"));
    assertNull(hospital.searchPatients("P004"));
}
@Test
public void testAllocateBeds() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient = new Inpatient(
        "P005",
        "David",
        "Williams",
        40,
        "Male",
        "Injury",
        PatientCategory.INPATIENT,
        "Ward 1",
        "");
    hospital.registerPatients(patient);
    assertTrue(hospital.allocateBeds("P005"));
    assertEquals(1, hospital.getOccupiedBeds());
}
@Test
public void testReleaseBeds() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient = new Inpatient(
        "P006",
        "James",
        "Brown",
        35,
        "Male",
        "Injury",
        PatientCategory.INPATIENT,
        "Ward 1",
        "");
    hospital.registerPatients(patient);
    hospital.allocateBeds("P006");
    assertTrue(hospital.releaseBeds("B01"));
    assertEquals(0, hospital.getOccupiedBeds());
}
@Test
public void testPreventDuplicatePatientID() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient1 = new PatientInformation(
        "P007",
        "John",
        "Smith",
        20,
        "Male",
        "Flu",
        PatientCategory.OUTPATIENT);
    PatientInformation patient2 = new PatientInformation(
        "P007",
        "Mary",
        "Jones",
        25,
        "Female",
        "Cold",
        PatientCategory.OUTPATIENT);
    assertTrue(hospital.registerPatients(patient1));
    assertFalse(hospital.registerPatients(patient2));
}
@Test
public void testPreventOutpatientBedAllocation() {
    HospitalSystem hospital = new HospitalSystem();

    PatientInformation patient = new PatientInformation(
        "P008",
        "John",
        "Smith",
        20,
        "Male",
        "Flu",
        PatientCategory.OUTPATIENT);
    hospital.registerPatients(patient);
    assertFalse(hospital.allocateBeds("P008"));
    assertEquals(0, hospital.getOccupiedBeds());
}
@Test
public void testAllBedsOccupied() {
    HospitalSystem hospital = new HospitalSystem();
    for (int i = 1; i <= 20; i++) {
        String patientID = String.format("P%03d", i);
    PatientInformation patient = new Inpatient(
        patientID,
        "Patient",
        "Test",
        30,
        "Male",
        "Condition",
        PatientCategory.INPATIENT,
        "Ward 1",
        "");
    hospital.registerPatients(patient);
    hospital.allocateBeds(patientID);
}
    assertEquals(20, hospital.getOccupiedBeds());
    PatientInformation extraPatient = new Inpatient(
        "P021",
        "Extra",
        "Patient",
        30,
        "Male",
        "Condition",
        PatientCategory.INPATIENT,
        "Ward 1",
        "");
    hospital.registerPatients(extraPatient);
    assertFalse(hospital.allocateBeds("P021"));
}
@Test
public void testSortByPatientID() {
    HospitalSystem hospital = new HospitalSystem();
    PatientInformation patient1 = new PatientInformation(
        "P003",
        "John",
        "Smith",
        20,
        "Male",
        "Flu",
        PatientCategory.OUTPATIENT);
    PatientInformation patient2 = new PatientInformation(
        "P001",
        "Mary",
        "Jones",
        25,
        "Female",
        "Cold",
    PatientCategory.OUTPATIENT);
    hospital.registerPatients(patient1);
    hospital.registerPatients(patient2);
    hospital.sortByPatientID();
    PatientInformation result = hospital.searchPatients("P001");
    assertNotNull(result);
    }
}