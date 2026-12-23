package com.learning.spring.controller;

import com.learning.spring.entity.Patient;
import com.learning.spring.entity.PatientHistory;
import com.learning.spring.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
public class PatientController {


    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<Patient> createPatient(@Valid @RequestBody Patient patient){
        return ResponseEntity.ok(patientService.createPatient(patient));
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatient(){
        return ResponseEntity.ok(patientService.getAllPatient());
    }

    @PostMapping("/history/{pid}")
    public ResponseEntity<Patient> createPatientHistory(
            @RequestBody PatientHistory patientHistory,
            @PathVariable Long pid){

        return ResponseEntity.ok(patientService.addHistory(pid,patientHistory));
    }
}
