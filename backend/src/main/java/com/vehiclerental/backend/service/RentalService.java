package com.vehiclerental.backend.service;

import com.vehiclerental.backend.dto.RentalRequestDTO;
import com.vehiclerental.backend.dto.RentalResponseDTO;

import com.vehiclerental.backend.entity.Rental;
import com.vehiclerental.backend.entity.Customer;
import com.vehiclerental.backend.entity.Vehicle;
import com.vehiclerental.backend.entity.Employee;

import com.vehiclerental.backend.exception.ResourceNotFoundException;

import com.vehiclerental.backend.repository.RentalRepository;
import com.vehiclerental.backend.repository.CustomerRepository;
import com.vehiclerental.backend.repository.VehicleRepository;
import com.vehiclerental.backend.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final EmployeeRepository employeeRepository;

    public RentalService(
            RentalRepository rentalRepository,
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            EmployeeRepository employeeRepository) {

        this.rentalRepository = rentalRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.employeeRepository = employeeRepository;
    }

    // Registrar renta
    public RentalResponseDTO save(RentalRequestDTO requestDTO) {

        Customer customer = customerRepository.findById(requestDTO.getIdCliente())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente no encontrado con el id: " + requestDTO.getIdCliente()
                ));

        Vehicle vehicle = vehicleRepository.findById(requestDTO.getIdVehiculo())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehículo no encontrado con el id: " + requestDTO.getIdVehiculo()
                ));

        Employee employee = employeeRepository.findById(requestDTO.getIdEmpleado())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Empleado no encontrado con el id: " + requestDTO.getIdEmpleado()
                ));

        Rental rental = new Rental();

        rental.setCliente(customer);
        rental.setVehiculo(vehicle);
        rental.setEmpleado(employee);
        rental.setFechaInicio(requestDTO.getFechaInicio());

        // Toda renta nueva comienza activa
        rental.setEstado("ACTIVA");

        // La devolución y la tarifa se determinan posteriormente
        rental.setFechaDevolucion(null);
        rental.setTarifa(null);

        Rental savedRental = rentalRepository.save(rental);

        return convertToDTO(savedRental);
    }

    // Buscar renta por ID
    public RentalResponseDTO findById(Integer id) {

        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Renta no encontrada con el id: " + id
                ));

        return convertToDTO(rental);
    }

    // Eliminar renta
    public void delete(Integer id) {

        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Renta no encontrada con el id: " + id
                ));

        rentalRepository.delete(rental);
    }

    // Convertir Entity a ResponseDTO
    private RentalResponseDTO convertToDTO(Rental rental) {

        RentalResponseDTO responseDTO = new RentalResponseDTO();

        responseDTO.setId(rental.getId());
        responseDTO.setIdCliente(rental.getCliente().getId());
        responseDTO.setIdVehiculo(rental.getVehiculo().getId());
        responseDTO.setIdEmpleado(rental.getEmpleado().getId());
        responseDTO.setFechaInicio(rental.getFechaInicio());
        responseDTO.setFechaDevolucion(rental.getFechaDevolucion());
        responseDTO.setTarifa(rental.getTarifa());
        responseDTO.setEstado(rental.getEstado());

        return responseDTO;
    }
}