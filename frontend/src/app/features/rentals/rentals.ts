
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import {
  RentalRequest,
  RentalResponse
} from '../../shared/models/rental.models';

@Injectable({
  providedIn: 'root'
})
export class RentalService {

  private readonly apiUrl = `${environment.apiUrl}/rentals`;

  constructor(private http: HttpClient) {}

  findAll(): Observable<RentalResponse[]> {
    return this.http.get<RentalResponse[]>(this.apiUrl);
  }

  findById(id: number): Observable<RentalResponse> {
    return this.http.get<RentalResponse>(`${this.apiUrl}/${id}`);
  }

  save(rental: RentalRequest): Observable<RentalResponse> {
    return this.http.post<RentalResponse>(this.apiUrl, rental);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  returnVehicle(id: number): Observable<RentalResponse> {
    return this.http.patch<RentalResponse>(
      `${this.apiUrl}/${id}/return`,
      {}
    );
  }
}
