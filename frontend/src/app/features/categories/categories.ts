
import { Component, OnInit, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { CategoryService } from './category.service';

import {
  CategoryRequest,
  CategoryResponse
} from '../../shared/models/category.models';

@Component({
  selector: 'app-categories',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './categories.html',
  styleUrl: './categories.css',
  changeDetection: ChangeDetectionStrategy.Eager
})
export class Categories implements OnInit {

  categories: CategoryResponse[] = [];

  categoryForm: CategoryRequest = {
    nombre: ''
  };

  searchId: number | null = null;
  searchedCategory: CategoryResponse | null = null;

  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private categoryService: CategoryService
  ) {}

  ngOnInit(): void {
    this.loadCategories();
  }

  loadCategories(): void {
    this.loading = true;
    this.errorMessage = '';

    this.categoryService.findAll().subscribe({
      next: (data: CategoryResponse[]) => {
        this.categories = data;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No fue posible cargar las categorías.';
        this.loading = false;
      }
    });
  }

  saveCategory(): void {
    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.categoryService.save(this.categoryForm).subscribe({
      next: () => {
        this.successMessage = 'Categoría registrada correctamente.';

        this.categoryForm = {
          nombre: ''
        };

        this.loadCategories();
      },
      error: () => {
        this.errorMessage = 'No fue posible registrar la categoría.';
        this.loading = false;
      }
    });
  }

  findCategory(): void {
    if (this.searchId === null || this.searchId <= 0) {
      this.errorMessage = 'Ingresa un ID válido.';
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';
    this.searchedCategory = null;

    this.categoryService.findById(this.searchId).subscribe({
      next: (data: CategoryResponse) => {
        this.searchedCategory = data;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No se encontró la categoría.';
        this.loading = false;
      }
    });
  }

  deleteCategory(id: number): void {
    const confirmed = confirm(
      '¿Estás seguro de eliminar esta categoría?'
    );

    if (!confirmed) {
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.categoryService.delete(id).subscribe({
      next: () => {
        this.successMessage = 'Categoría eliminada correctamente.';
        this.searchedCategory = null;
        this.loadCategories();
      },
      error: () => {
        this.errorMessage = 'No fue posible eliminar la categoría.';
        this.loading = false;
      }
    });
  }
}

