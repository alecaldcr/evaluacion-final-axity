package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.entity.Rental;
import com.vehiclerental.backend.service.RentalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {
    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping("/{id}")
    public Rental findById(@PathVariable Integer id) {
        return rentalService.findById(id);
    }

    @PostMapping
    public Rental save(@RequestBody Rental rental) {
        System.out.println("============" + rental + "==========");
        return rentalService.save(rental);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        rentalService.delete(id);
    }
}
