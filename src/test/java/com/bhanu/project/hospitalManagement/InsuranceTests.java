package com.bhanu.project.hospitalManagement;


import com.bhanu.project.hospitalManagement.entity.Appointment;
import com.bhanu.project.hospitalManagement.entity.Insurance;
import com.bhanu.project.hospitalManagement.entity.Patient;
import com.bhanu.project.hospitalManagement.service.AppointmentService;
import com.bhanu.project.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;


    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 12))
                .build();
        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

        Patient newPatient = insuranceService.disAssociateInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
        .appointmentTime(LocalDateTime.of(2025, 1, 14, 0, 0))
                .reason("Cancer")
                .build();
        Appointment newAppointment = appointmentService.createAppointment(appointment, 1L, 2L);
        System.out.println(newAppointment);

        Appointment updatedAppointment = appointmentService.reAssignAppointmentToAnotherDoctor(newAppointment.getId(), 3L);
        System.out.println(updatedAppointment);
    }
}
