package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.dto.VehicleCategoryRequestDTO;
import com.vehiclerental.backend.dto.VehicleCategoryResponseDTO;
import com.vehiclerental.backend.service.VehicleCategoryService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class VehicleCategoryController {

    private final VehicleCategoryService vehicleCategoryService;

    public VehicleCategoryController(VehicleCategoryService vehicleCategoryService) {
        this.vehicleCategoryService = vehicleCategoryService;
    }

    // GET /api/categories
    @GetMapping
    public List<VehicleCategoryResponseDTO> getAllVehicleCategories() {

        return vehicleCategoryService.getAllVehicleCategories();
    }

    // GET /api/categories/{id}
    @GetMapping("/{id}")
    public VehicleCategoryResponseDTO findById(@PathVariable Integer id) {

        return vehicleCategoryService.findById(id);
    }

    // POST /api/categories
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleCategoryResponseDTO save(
            @RequestBody VehicleCategoryRequestDTO requestDTO) {

        return vehicleCategoryService.save(requestDTO);
    }

    // DELETE /api/categories/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {

        vehicleCategoryService.delete(id);
    }
}