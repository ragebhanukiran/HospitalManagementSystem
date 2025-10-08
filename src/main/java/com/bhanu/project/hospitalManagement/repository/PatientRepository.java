package com.bhanu.project.hospitalManagement.repository;

import java.time.LocalDate;
import java.util.List;

import com.bhanu.project.hospitalManagement.dto.BloodGroupResponseEntity;
import com.bhanu.project.hospitalManagement.entity.type.BloodGroup;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bhanu.project.hospitalManagement.entity.Patient;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PatientRepository extends JpaRepository<Patient, Long>{

    Patient findByName(String name);
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
    List<Patient> findByBirthDateBetween(LocalDate startDate, LocalDate endDate);
    List<Patient> findByNameContaining(String query);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroup bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.birthDate>:birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

    @Query("SELECT new com.bhanu.project.hospitalManagement.dto.BloodGroupResponseEntity(p.bloodGroup, COUNT(p)) " +
            "FROM Patient p " +
            "GROUP BY p.bloodGroup")
    List<BloodGroupResponseEntity> countEachBloodGroup();
    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);


    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    List<Patient> findAllPatientsWithAppointment();


//    paginations gives only some data to the front end not bomabrding entire data like 20 names to show from 1000 etc for that we need to use Page object
//    and use the pass Pageable object so we get lots of methods to use from Paageable
    @Query(value = "SELECT * FROM patient", countQuery = "SELECT count(*) FROM patient", nativeQuery = true)
    Page<Patient> findAllPatients(PageRequest of);

    //    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointment();
//    we can get in <List>Patients by passing Pageable object
}
