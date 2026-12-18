
import { Routes } from '@angular/router';

import { Login } from './features/auth/login/login';
import { Dashboard } from './features/dashboard/dashboard/dashboard';
import { MainLayout } from './features/layout/main-layout/main-layout';

import { Vehicles } from './features/vehicles/vehicles';
import { Customers } from './features/customers/customers';
import { Employees } from './features/employees/employees';
import { Categories } from './features/categories/categories';
import { Rentals } from './features/rentals/rentals';

import { authGuard } from './core/guards/auth-guard';

export const routes: Routes = [

  {
    path: 'login',
    component: Login
  },

  {
    path: '',
    component: MainLayout,
    canActivate: [authGuard],
    children: [

      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full'
      },

      {
        path: 'dashboard',
        component: Dashboard
      },

      {
        path: 'vehicles',
        component: Vehicles
      },

      {
        path: 'customers',
        component: Customers
      },

      {
        path: 'employees',
        component: Employees
      },

      {
        path: 'categories',
        component: Categories
      },

      {
        path: 'rentals',
        component: Rentals
      }

    ]
  },

  {
    path: '**',
    redirectTo: 'dashboard'
  }

];
