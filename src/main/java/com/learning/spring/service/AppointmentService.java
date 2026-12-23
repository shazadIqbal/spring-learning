package com.learning.spring.service;

import com.learning.spring.entity.Appointment;
import com.learning.spring.entity.Doctor;
import com.learning.spring.entity.Patient;
import com.learning.spring.model.AppointmentDTO;
import com.learning.spring.repository.AppointmentRepository;
import com.learning.spring.repository.DoctorRepository;
import com.learning.spring.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(DoctorRepository doctorRepository, PatientRepository patientRepository, AppointmentRepository appointmentRepository) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public String book(AppointmentDTO appointmentDTO) {

        Doctor doctor = doctorRepository.findById(appointmentDTO.getDoctorId())
                .orElseThrow(()-> new RuntimeException("Doctor not Found"));

        Patient patient = patientRepository.findById(appointmentDTO.getPatientId())
                .orElseThrow(()->new RuntimeException(" patient not found"));

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(appointmentDTO.getDateTime());
        appointment.setStatus("ACTIVE");


        appointmentRepository.save(appointment);

        return "Appointment Created successfully";

    }
}
