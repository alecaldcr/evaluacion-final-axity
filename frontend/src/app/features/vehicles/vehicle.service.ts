
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import {
  VehicleRequest,
  VehicleResponse
} from '../../shared/models/vehicle.models';

@Injectable({
  providedIn: 'root'
})

export class VehicleService {

  private readonly apiUrl = `${environment.apiUrl}/vehicles`;

  constructor(private http: HttpClient) {}

  findAll(): Observable<VehicleResponse[]> {
    return this.http.get<VehicleResponse[]>(this.apiUrl);
  }

  findById(id: number): Observable<VehicleResponse> {
    return this.http.get<VehicleResponse>(`${this.apiUrl}/${id}`);
  }

  save(vehicle: VehicleRequest): Observable<VehicleResponse> {
    return this.http.post<VehicleResponse>(this.apiUrl, vehicle);
  }

  update(id: number, vehicle: VehicleRequest): Observable<VehicleResponse> {
    return this.http.put<VehicleResponse>(
      `${this.apiUrl}/${id}`,
      vehicle
    );
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}

