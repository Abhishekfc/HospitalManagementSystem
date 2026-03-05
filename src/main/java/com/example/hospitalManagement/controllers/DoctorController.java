package com.example.hospitalManagement.controllers;

import com.example.hospitalManagement.models.Doctor;
import com.example.hospitalManagement.models.Patient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    @GetMapping
    public List<Doctor> getAllDoctors(){
        System.out.println("Fetching the doctors");
        return null;
    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor){
        System.out.println("Creating Doctor");
        return doctor;
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
        System.out.println("Fetching Doctor by Id");
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id){
    }
}
