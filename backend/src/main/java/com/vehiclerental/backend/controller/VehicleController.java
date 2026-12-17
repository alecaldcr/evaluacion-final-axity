package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.entity.Vehicle;
import com.vehiclerental.backend.service.VehicleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/{id}")
    public Vehicle findById(@PathVariable Integer id) {
        return vehicleService.findById(id);
    }

    @PostMapping
    public Vehicle save(@RequestBody Vehicle vehicle){
        return vehicleService.save(vehicle);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        vehicleService.delete(id);
    }
}
