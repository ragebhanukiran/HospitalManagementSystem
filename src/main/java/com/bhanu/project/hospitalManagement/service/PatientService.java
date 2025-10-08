package com.bhanu.project.hospitalManagement.service;

import com.bhanu.project.hospitalManagement.entity.Patient;
import com.bhanu.project.hospitalManagement.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient getPatient(Long id){
        Patient p1 = patientRepository.findById(id).orElseThrow();
        return p1;
    }
}
