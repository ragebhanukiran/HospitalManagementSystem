package com.bhanu.project.hospitalManagement;
import com.bhanu.project.hospitalManagement.service.PatientService;

import org.springframework.boot.test.context.SpringBootTest;

import com.bhanu.project.hospitalManagement.entity.Patient;
import com.bhanu.project.hospitalManagement.repository.PatientRepository;

import org.springframework.data.domain.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@SpringBootTest
public class PatientTests{
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patients = patientRepository.findAllPatientsWithAppointment();
        for (Patient patient : patients) {
            System.out.println(patient);
            if (patient.getAppointments() != null && !patient.getAppointments().isEmpty()) {
                for (var appointment : patient.getAppointments()) {
                    System.out.println("  Appointment: " + appointment);
                }
            } else {
                System.out.println("  No appointments");
            }
        }
    }
    @Test
    public void testTransactionalMethods(){

//        Patient p1 = patientService.getPatient(5L);
//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1985, 04, 12), "bobj@example.com");
//        List<Patient> patientList = patientRepository.findByNameContaining("Al");
//        for(Patient p : patientList){
//            System.out.println(p);
//        }
//        System.out.println(p1);
//        List<Patient> patients2 = patientRepository.findByBloodGroup(BloodGroup.A_POSITIVE);
//        for(Patient px: patients2){
//            System.out.println(px);
//        }
//        List<Patient> patients = patientRepository.findByBornAfterDate(LocalDate.of(1990, 03,1));
//        for(Patient p : patients){
//            System.out.println(p);
//        }

//        List<BloodGroupResponseEntity> bloodGroups = patientRepository.countEachBloodGroup();
//        for(BloodGroupResponseEntity bld : bloodGroups){
//            System.out.println(bld);
//        }

//        Page<Patient> patientPage = patientRepository.findAllPatients(PageRequest.of(1 , 2, Sort.by("name")));
//
//        for (Patient patient : patientPage.getContent()) {
//            System.out.println(patient);
//        }
        List<Patient> patients = patientRepository.findAll();

        for (Patient patient : patients) {
            System.out.println(patient);
        }

    }


}