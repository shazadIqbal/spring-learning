package com.learning.spring.service;

import com.learning.spring.entity.Patient;
import com.learning.spring.entity.PatientHistory;
import com.learning.spring.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {


    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatient() {
        return patientRepository.findAll();
    }

    public Patient addHistory(Long pid, PatientHistory patientHistory) {
       Optional<Patient> patient = patientRepository.findById(pid);
       if(patient.isEmpty()){
           throw new RuntimeException("Patient is not found");
       }
       Patient patient1 = patient.get();
       patientHistory.setPatient(patient1);
       patient1.getPatientHistoryList().add(patientHistory);
       return patientRepository.save(patient1);
    }
}
