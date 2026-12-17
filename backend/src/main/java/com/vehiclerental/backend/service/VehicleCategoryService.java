package com.vehiclerental.backend.service;

import com.vehiclerental.backend.dto.VehicleCategoryRequestDTO;
import com.vehiclerental.backend.dto.VehicleCategoryResponseDTO;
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

    // Consultar todas las categorías
    public List<VehicleCategoryResponseDTO> getAllVehicleCategories() {

        return vehicleCategoryRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Buscar categoría por ID
    public VehicleCategoryResponseDTO findById(Integer id) {

        VehicleCategory category = vehicleCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Categoría no encontrada con el id: " + id
                ));

        return convertToDTO(category);
    }

    // Registrar categoría
    public VehicleCategoryResponseDTO save(VehicleCategoryRequestDTO requestDTO) {

        VehicleCategory category = new VehicleCategory();

        category.setNombre(requestDTO.getNombre());

        VehicleCategory savedCategory = vehicleCategoryRepository.save(category);

        return convertToDTO(savedCategory);
    }

    // Eliminar categoría
    public void delete(Integer id) {

        VehicleCategory category = vehicleCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Categoría no encontrada con el id: " + id
                ));

        vehicleCategoryRepository.delete(category);
    }

    // Entity a DTO
    private VehicleCategoryResponseDTO convertToDTO(VehicleCategory category) {

        VehicleCategoryResponseDTO responseDTO = new VehicleCategoryResponseDTO();

        responseDTO.setId(category.getId());
        responseDTO.setNombre(category.getNombre());

        return responseDTO;
    }
}