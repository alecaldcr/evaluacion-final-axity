package com.vehiclerental.backend.service;

import com.vehiclerental.backend.dto.VehicleRequestDTO;
import com.vehiclerental.backend.dto.VehicleResponseDTO;
import com.vehiclerental.backend.entity.Vehicle;
import com.vehiclerental.backend.entity.VehicleCategory;
import com.vehiclerental.backend.exception.ResourceNotFoundException;
import com.vehiclerental.backend.repository.VehicleRepository;
import com.vehiclerental.backend.repository.VehicleCategoryRepository;

import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleCategoryRepository categoryRepository;

    public VehicleService(
            VehicleRepository vehicleRepository,
            VehicleCategoryRepository categoryRepository) {

        this.vehicleRepository = vehicleRepository;
        this.categoryRepository = categoryRepository;
    }

    // Registrar vehículo
    public VehicleResponseDTO save(VehicleRequestDTO requestDTO) {

        VehicleCategory category = categoryRepository.findById(
                requestDTO.getIdCategoria()
        ).orElseThrow(() -> new ResourceNotFoundException(
                "Categoría no encontrada con el id: " + requestDTO.getIdCategoria()
        ));

        Vehicle vehicle = new Vehicle();

        vehicle.setMarca(requestDTO.getMarca());
        vehicle.setModelo(requestDTO.getModelo());
        vehicle.setCategoria(category);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return convertToDTO(savedVehicle);
    }

    // Buscar vehículo
    public VehicleResponseDTO findById(Integer id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehículo no encontrado con el identificador: " + id
                ));

        return convertToDTO(vehicle);
    }

    // Eliminar vehículo
    public void delete(Integer id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehículo no encontrado con el identificador: " + id
                ));

        vehicleRepository.delete(vehicle);
    }

    // Entity a DTO
    private VehicleResponseDTO convertToDTO(Vehicle vehicle) {

        VehicleResponseDTO responseDTO = new VehicleResponseDTO();

        responseDTO.setId(vehicle.getId());
        responseDTO.setMarca(vehicle.getMarca());
        responseDTO.setModelo(vehicle.getModelo());
        responseDTO.setIdCategoria(vehicle.getCategoria().getId());

        return responseDTO;
    }
}
