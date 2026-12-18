
import { Component, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { EmployeeService } from './employee.service';

import {
  EmployeeRequest,
  EmployeeResponse
} from '../../shared/models/employee.models';

@Component({
  selector: 'app-employees',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './employees.html',
  styleUrl: './employees.css',
  changeDetection: ChangeDetectionStrategy.Eager
})
export class Employees {

  employeeForm: EmployeeRequest = this.createEmptyForm();

  employee: EmployeeResponse | null = null;
  searchId: number | null = null;

  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private employeeService: EmployeeService
  ) {}

  saveEmployee(): void {
    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.employeeService.save(this.employeeForm).subscribe({
      next: () => {
        this.successMessage = 'Empleado registrado correctamente.';
        this.employeeForm = this.createEmptyForm();
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No fue posible registrar el empleado.';
        this.loading = false;
      }
    });
  }

  findEmployee(): void {
    if (this.searchId === null || this.searchId <= 0) {
      this.errorMessage = 'Ingresa un ID de empleado válido.';
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';
    this.employee = null;

    this.employeeService.findById(this.searchId).subscribe({
      next: (data: EmployeeResponse) => {
        this.employee = data;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No se encontró el empleado o no fue posible consultarlo.';
        this.loading = false;
      }
    });
  }

  deleteEmployee(): void {
    if (this.employee === null) {
      return;
    }

    const confirmed = confirm(
      `¿Estás seguro de eliminar al empleado ${this.employee.nombreCompleto}?`
    );

    if (!confirmed) {
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.employeeService.delete(this.employee.id).subscribe({
      next: () => {
        this.successMessage = 'Empleado eliminado correctamente.';
        this.employee = null;
        this.searchId = null;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No fue posible eliminar el empleado.';
        this.loading = false;
      }
    });
  }

  private createEmptyForm(): EmployeeRequest {
    return {
      numeroEmpleado: '',
      nombreCompleto: '',
      fechaNacimiento: '',
      telefono: '',
      usuario: '',
      contrasenia: ''
    };
  }
}
