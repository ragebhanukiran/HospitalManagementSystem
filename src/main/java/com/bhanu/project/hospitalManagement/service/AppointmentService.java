package com.bhanu.project.hospitalManagement.service;

import com.bhanu.project.hospitalManagement.entity.Appointment;
import com.bhanu.project.hospitalManagement.entity.Doctor;
import com.bhanu.project.hospitalManagement.entity.Patient;
import com.bhanu.project.hospitalManagement.repository.AppointmentRepository;
import com.bhanu.project.hospitalManagement.repository.DoctorRepository;
import com.bhanu.project.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment, Long doctorId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        if (appointment.getId() != null) throw new IllegalArgumentException("Appointment should not have ID");
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);//to maintain consistency

        Appointment savedAppointment = appointmentRepository.save(appointment);
        return savedAppointment;
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long newDoctorId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor newDoctor = doctorRepository.findById(newDoctorId).orElseThrow();
        appointment.setDoctor(newDoctor);
        newDoctor.getAppointments().add(appointment);//to maintain consistency
        return appointment;
    }
}
