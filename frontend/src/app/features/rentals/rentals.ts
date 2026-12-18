
import { Component, OnInit, inject, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { RentalService } from './rental.service';
import {
  RentalRequest,
  RentalResponse
} from '../../shared/models/rental.models';

@Component({
  selector: 'app-rentals',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './rentals.html',
  styleUrl: './rentals.css',
  changeDetection: ChangeDetectionStrategy.Eager
})
export class Rentals implements OnInit {

  private rentalService = inject(RentalService);

  rental: RentalRequest = this.emptyRental();

  searchedRental: RentalResponse | null = null;

  searchId: number | null = null;

  message = '';
  errorMessage = '';
  loading = false;

  ngOnInit(): void {}

  private emptyRental(): RentalRequest {
    return {
      idCliente: 0,
      idVehiculo: 0,
      idEmpleado: 0,
      fechaInicio: ''
    };
  }

  saveRental(): void {
    this.message = '';
    this.errorMessage = '';

    if (
      this.rental.idCliente <= 0 ||
      this.rental.idVehiculo <= 0 ||
      this.rental.idEmpleado <= 0 ||
      !this.rental.fechaInicio
    ) {
      this.errorMessage = 'Completa todos los campos correctamente.';
      return;
    }

    this.loading = true;

    this.rentalService.save(this.rental).subscribe({
      next: (response) => {
        this.message = `Renta registrada correctamente. ID: ${response.id}`;
        this.rental = this.emptyRental();
        this.loading = false;
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'No fue posible registrar la renta.';
        this.loading = false;
      }
    });
  }

  searchRental(): void {
    this.message = '';
    this.errorMessage = '';
    this.searchedRental = null;

    if (!this.searchId || this.searchId <= 0) {
      this.errorMessage = 'Ingresa un ID de renta válido.';
      return;
    }

    this.loading = true;

    this.rentalService.findById(this.searchId).subscribe({
      next: (response) => {
        this.searchedRental = response;
        this.loading = false;
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'No se encontró la renta.';
        this.loading = false;
      }
    });
  }

  deleteRental(): void {
    if (!this.searchedRental) {
      return;
    }

    const id = this.searchedRental.id;

    if (!confirm(`¿Deseas eliminar la renta ${id}?`)) {
      return;
    }

    this.message = '';
    this.errorMessage = '';
    this.loading = true;

    this.rentalService.delete(id).subscribe({
      next: () => {
        this.message = 'Renta eliminada correctamente.';
        this.searchedRental = null;
        this.searchId = null;
        this.loading = false;
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'No fue posible eliminar la renta.';
        this.loading = false;
      }
    });
  }
}

