
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { VehicleService } from './vehicle.service';
import { CategoryService } from '../categories/category.service';

import {
  VehicleRequest,
  VehicleResponse
} from '../../shared/models/vehicle.models';

import { CategoryResponse } from '../../shared/models/category.models';

@Component({
  selector: 'app-vehicles',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './vehicles.html',
  styleUrl: './vehicles.css'
})
export class Vehicles implements OnInit {

  vehicles: VehicleResponse[] = [];
  categories: CategoryResponse[] = [];

  vehicle: VehicleRequest = {
    marca: '',
    modelo: '',
    idCategoria: 0
  };

  editingId: number | null = null;
  errorMessage = '';
  successMessage = '';
  loading = false;

  constructor(
    private vehicleService: VehicleService,
    private categoryService: CategoryService
  ) {}

  ngOnInit(): void {
    this.loadVehicles();
    this.loadCategories();
  }

  loadVehicles(): void {
    this.vehicleService.findAll().subscribe({
      next: (data: VehicleResponse[]) => {
        this.vehicles = data;
      },
      error: () => {
        this.errorMessage = 'No fue posible cargar los vehículos.';
      }
    });
  }

  loadCategories(): void {
    this.categoryService.findAll().subscribe({
      next: (data: CategoryResponse[]) => {
        this.categories = data;
      },
      error: () => {
        this.errorMessage = 'No fue posible cargar las categorías.';
      }
    });
  }

  saveVehicle(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (
      !this.vehicle.marca.trim() ||
      !this.vehicle.modelo.trim() ||
      this.vehicle.idCategoria <= 0
    ) {
      this.errorMessage = 'Completa todos los campos.';
      return;
    }

    this.loading = true;

    const request = this.editingId === null
      ? this.vehicleService.save(this.vehicle)
      : this.vehicleService.update(this.editingId, this.vehicle);

    request.subscribe({
      next: () => {
        this.loading = false;

        this.successMessage = this.editingId === null
          ? 'Vehículo registrado correctamente.'
          : 'Vehículo actualizado correctamente.';

        this.resetForm();
        this.loadVehicles();
      },
      error: () => {
        this.loading = false;
        this.errorMessage = 'No fue posible guardar el vehículo.';
      }
    });
  }

  editVehicle(vehicle: VehicleResponse): void {
    this.editingId = vehicle.id;

    this.vehicle = {
      marca: vehicle.marca,
      modelo: vehicle.modelo,
      idCategoria: vehicle.idCategoria
    };

    this.successMessage = '';
    this.errorMessage = '';
  }

  deleteVehicle(id: number): void {
    if (!confirm('¿Estás seguro de eliminar este vehículo?')) {
      return;
    }

    this.vehicleService.delete(id).subscribe({
      next: () => {
        this.successMessage = 'Vehículo eliminado correctamente.';
        this.loadVehicles();
      },
      error: () => {
        this.errorMessage = 'No fue posible eliminar el vehículo.';
      }
    });
  }

  resetForm(): void {
    this.vehicle = {
      marca: '',
      modelo: '',
      idCategoria: 0
    };

    this.editingId = null;
  }
}
