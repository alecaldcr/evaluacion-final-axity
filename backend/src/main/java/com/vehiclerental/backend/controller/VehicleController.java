
package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.VehicleRequestDTO;
import com.vehiclerental.backend.dto.VehicleResponseDTO;
import com.vehiclerental.backend.service.VehicleService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // GET /api/vehicles
    @GetMapping
    public List<VehicleResponseDTO> findAll() {
        return vehicleService.findAll();
    }

    // GET /api/vehicles/{id}
    @GetMapping("/{id}")
    public VehicleResponseDTO findById(@PathVariable Integer id) {
        return vehicleService.findById(id);
    }

    // POST /api/vehicles
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponseDTO save(
            @RequestBody VehicleRequestDTO requestDTO) {

        return vehicleService.save(requestDTO);
    }

    // PUT /api/vehicles/{id}
    @PutMapping("/{id}")
    public VehicleResponseDTO update(
            @PathVariable Integer id,
            @RequestBody VehicleRequestDTO requestDTO) {

        return vehicleService.update(id, requestDTO);
    }

    // DELETE /api/vehicles/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        vehicleService.delete(id);
    }
}
