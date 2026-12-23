package com.learning.spring.controller;

import com.learning.spring.model.AppointmentDTO;
import com.learning.spring.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public ResponseEntity<String> book(@RequestBody AppointmentDTO appointmentDTO){
        return ResponseEntity
                .ok(appointmentService.book(appointmentDTO));
    }

}
