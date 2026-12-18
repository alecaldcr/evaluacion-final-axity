
import { Component, OnInit, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { CustomerService } from './customers.service';
import {
  CustomerRequest,
  CustomerResponse
} from '../../shared/models/customer.models';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './customers.html',
  styleUrl: './customers.css',
  changeDetection: ChangeDetectionStrategy.Eager
})
export class Customers implements OnInit {

  customers: CustomerResponse[] = [];

  customerForm: CustomerRequest = {
    nombre: '',
    fechaNacimiento: '',
    telefono: ''
  };

  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private customerService: CustomerService
  ) {}

  ngOnInit(): void {
    this.loadCustomers();
  }

  loadCustomers(): void {
    this.loading = true;
    this.errorMessage = '';

    this.customerService.findAll().subscribe({
      next: (data: CustomerResponse[]) => {
        this.customers = data;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No fue posible cargar los clientes.';
        this.loading = false;
      }
    });
  }

  saveCustomer(): void {
    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.customerService.save(this.customerForm).subscribe({
      next: () => {
        this.successMessage = 'Cliente registrado correctamente.';

        this.customerForm = {
          nombre: '',
          fechaNacimiento: '',
          telefono: ''
        };

        this.loadCustomers();
      },
      error: () => {
        this.errorMessage = 'No fue posible registrar el cliente.';
        this.loading = false;
      }
    });
  }
}
