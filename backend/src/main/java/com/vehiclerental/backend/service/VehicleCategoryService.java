package com.vehiclerental.backend.service;

import com.vehiclerental.backend.entity.VehicleCategory;
import com.vehiclerental.backend.exception.ResourceNotFoundException;
import com.vehiclerental.backend.repository.VehicleCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleCategoryService {
    private final VehicleCategoryRepository vehicleCategoryRepository;

    public VehicleCategoryService(VehicleCategoryRepository vehicleCategoryRepository) {
        this.vehicleCategoryRepository = vehicleCategoryRepository;
    }

    public List<VehicleCategory> getAllVehicleCategories() {
        return vehicleCategoryRepository.findAll();
    }

    public VehicleCategory findById(Integer id) {
        return vehicleCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(("Categoría no encontrada" + id)));
    }

    public VehicleCategory save(VehicleCategory vehicleCategory) {
        return vehicleCategoryRepository.save(vehicleCategory);
    }

    public void delete(Integer id) {
        vehicleCategoryRepository.delete(findById(id));
    }
}
