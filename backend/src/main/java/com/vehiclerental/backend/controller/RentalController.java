package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.RentalRequestDTO;
import com.vehiclerental.backend.dto.RentalResponseDTO;
import com.vehiclerental.backend.service.RentalService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    // GET /api/rentals/{id}
    @GetMapping("/{id}")
    public RentalResponseDTO findById(@PathVariable Integer id) {

        return rentalService.findById(id);
    }

    // POST /api/rentals
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RentalResponseDTO save(
            @RequestBody RentalRequestDTO requestDTO) {

        return rentalService.save(requestDTO);
    }

    // DELETE /api/rentals/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {

        rentalService.delete(id);
    }
}