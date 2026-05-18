package com.apartments.service;

import com.apartments.entity.Apartment;
import com.apartments.repository.ApartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApartmentService {

    @Autowired
    private ApartmentRepository repository;
    // Create
    public Apartment saveApartment(Apartment apartment) {

        return repository.save(apartment);
    }

    // Read All
    public List<Apartment> getAllApartments() {

        return repository.findAll();
    }

    // Read By ID
    public Optional<Apartment> getApartmentById(Long id) {

        return repository.findById(id);
    }

    // Update
    public Apartment updateApartment(Long id, Apartment apartment) {

        Apartment existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found"));

        existing.setApartmentName(apartment.getApartmentName());
        existing.setApartmentAssociationName(apartment.getApartmentAssociationName());
        existing.setFloorCount(apartment.getFloorCount());
        existing.setSecurityType(apartment.getSecurityType());
        existing.setCity(apartment.getCity());
        existing.setPincode(apartment.getPincode());
        existing.setState(apartment.getState());
        existing.setCountryCode(apartment.getCountryCode());
        existing.setPhonenumber(apartment.getPhonenumber());
        existing.setEmailId(apartment.getEmailId());

        return repository.save(existing);
    }

    // Delete
    public String deleteApartment(Long id) {
        repository.deleteById(id);
        return "Apartment deleted successfully";
    }
}
