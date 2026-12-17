package com.vehiclerental.backend.service;

import com.vehiclerental.backend.entity.Rental;
import com.vehiclerental.backend.exception.ResourceNotFoundException;
import com.vehiclerental.backend.repository.RentalRepository;
import org.springframework.stereotype.Service;

@Service
public class RentalService {
    private  final RentalRepository rentalRepository;

    public RentalService(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    public Rental findById(Integer id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Renta no encontrada con el id " + id));
    }

    public Rental save(Rental rental) {
        return rentalRepository.save(rental);
    }

    public void delete(Integer id) {
        rentalRepository.deleteById(id);
    }
}
