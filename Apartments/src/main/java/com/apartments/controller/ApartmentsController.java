package com.apartments.controller;

import com.apartments.entity.Apartment;
import com.apartments.service.ApartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/apartments")
public class ApartmentsController {


    @Autowired
    private ApartmentService service;

    @GetMapping("/test")
    public String test(){
        System.out.println("Start of test metthod");
        return " My Appartment Application is working";
    }


    // Create
    @PostMapping
    public Apartment createApartment(@RequestBody Apartment apartment) {
        return service.saveApartment(apartment);
    }

    // Get All
    @GetMapping
    public List<Apartment> getAllApartments() {
        return service.getAllApartments();
    }

    // Get By ID
    @GetMapping("/{id}")
    public Optional<Apartment> getApartmentById(@PathVariable Long id) {
        return service.getApartmentById(id);
    }

    // Update
    @PutMapping("/{id}")
    public Apartment updateApartment(@PathVariable Long id,
                                     @RequestBody Apartment apartment) {
        return service.updateApartment(id, apartment);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteApartment(@PathVariable Long id) {
         return service.deleteApartment(id);
    }

}
