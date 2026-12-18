
import { Injectable, inject } from '@angular/core';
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

  private http = inject(HttpClient);
  private apiUrl = `${environment.apiUrl}/rentals`;

  findById(id: number): Observable<RentalResponse> {
    return this.http.get<RentalResponse>(`${this.apiUrl}/${id}`);
  }

  save(rental: RentalRequest): Observable<RentalResponse> {
    return this.http.post<RentalResponse>(this.apiUrl, rental);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
