package com.example.hospitalManagement.controllers;

import com.example.hospitalManagement.models.Appointment;
import com.example.hospitalManagement.models.Doctor;
import com.example.hospitalManagement.models.Patient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
    @GetMapping
    public List<Appointment> getAllAppointments(){
        System.out.println("Fetching the appointments");
        return null;
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment){
        System.out.println("Creating appointment");
        return appointment;
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id){
        System.out.println("Fetching Appointment by Id");
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id){
    }

    @PutMapping("/{id}")
    public void updateAppointment(@PathVariable Long id){
    }
}
