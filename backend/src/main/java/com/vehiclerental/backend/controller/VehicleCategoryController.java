package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.entity.VehicleCategory;
import com.vehiclerental.backend.service.VehicleCategoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/categories")
public class VehicleCategoryController {
    private final VehicleCategoryService vehicleCategoryService;

    public VehicleCategoryController(VehicleCategoryService vehicleCategoryService) {
        this.vehicleCategoryService = vehicleCategoryService;
    }

    @GetMapping("/{id}")
    public VehicleCategory findById(@PathVariable Integer id) {
        return vehicleCategoryService.findById(id);
    }

    @PostMapping
    public VehicleCategory save(@RequestBody VehicleCategory vehicleCategory) {
        return vehicleCategoryService.save(vehicleCategory);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        vehicleCategoryService.delete(id);
    }
}
