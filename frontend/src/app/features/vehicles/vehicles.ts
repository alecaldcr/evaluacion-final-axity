
import { Component, OnInit, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { VehicleService } from './vehicle.service';
import { CategoryService } from '../categories/category.service';

import {
  VehicleRequest,
  VehicleResponse
} from '../../shared/models/vehicle.models';

import {
  CategoryResponse
} from '../../shared/models/category.models';

@Component({
  selector: 'app-vehicles',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './vehicles.html',
  styleUrl: './vehicles.css',
  changeDetection: ChangeDetectionStrategy.Eager
})
export class Vehicles implements OnInit {

  vehicles: VehicleResponse[] = [];
  categories: CategoryResponse[] = [];

  vehicleForm: VehicleRequest = {
    marca: '',
    modelo: '',
    idCategoria: 0
  };

  editingId: number | null = null;
  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private vehicleService: VehicleService,
    private categoryService: CategoryService
  ) {}

  ngOnInit(): void {
    this.loadVehicles();
    this.loadCategories();
  }

  loadVehicles(): void {
    this.loading = true;
    this.errorMessage = '';

    this.vehicleService.findAll().subscribe({
      next: (data: VehicleResponse[]) => {
        this.vehicles = data;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No fue posible cargar los vehículos.';
        this.loading = false;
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
    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    if (this.editingId === null) {
      this.vehicleService.save(this.vehicleForm).subscribe({
        next: () => {
          this.successMessage = 'Vehículo registrado correctamente.';
          this.resetForm();
          this.loadVehicles();
        },
        error: () => {
          this.errorMessage = 'No fue posible registrar el vehículo.';
          this.loading = false;
        }
      });
    } else {
      this.vehicleService.update(
        this.editingId,
        this.vehicleForm
      ).subscribe({
        next: () => {
          this.successMessage = 'Vehículo actualizado correctamente.';
          this.resetForm();
          this.loadVehicles();
        },
        error: () => {
          this.errorMessage = 'No fue posible actualizar el vehículo.';
          this.loading = false;
        }
      });
    }
  }

  editVehicle(vehicle: VehicleResponse): void {
    this.editingId = vehicle.id;

    this.vehicleForm = {
      marca: vehicle.marca,
      modelo: vehicle.modelo,
      idCategoria: vehicle.idCategoria
    };

    this.errorMessage = '';
    this.successMessage = '';
  }

  deleteVehicle(id: number): void {
    const confirmed = confirm(
      '¿Estás seguro de eliminar este vehículo?'
    );

    if (!confirmed) {
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.vehicleService.delete(id).subscribe({
      next: () => {
        this.successMessage = 'Vehículo eliminado correctamente.';
        this.loadVehicles();
      },
      error: () => {
        this.errorMessage = 'No fue posible eliminar el vehículo.';
        this.loading = false;
      }
    });
  }

  cancelEdit(): void {
    this.resetForm();
  }

  private resetForm(): void {
    this.editingId = null;

    this.vehicleForm = {
      marca: '',
      modelo: '',
      idCategoria: 0
    };
  }
}
