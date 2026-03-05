package com.example.hospitalManagement.controllers;

import com.example.hospitalManagement.models.Appointment;
import com.example.hospitalManagement.models.Bill;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {
    @GetMapping
    public List<Bill> getAllBills(){
        System.out.println("Fetching the bills");
        return null;
    }

    @PostMapping
    public Bill createBill(@RequestBody Bill bill){
        System.out.println("Creating bill");
        return bill;
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id){
        System.out.println("Fetching Bill by Id");
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id){
    }

    @PutMapping("/{id}")
    public void updateBill(@PathVariable Long id){
    }
}
