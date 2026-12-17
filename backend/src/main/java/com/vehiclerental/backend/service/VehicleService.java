package com.vehiclerental.backend.service;

import com.vehiclerental.backend.entity.Vehicle;
import com.vehiclerental.backend.exception.ResourceNotFoundException;
import com.vehiclerental.backend.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle findById(Integer id) {
        return vehicleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(("Vehiculo no encontrado con el idenificador: " + id)));
    }

    public Vehicle save(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void delete(Integer id) {
        vehicleRepository.delete(findById(id));
    }
}
