import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
@Injectable({
  providedIn: 'root'
})
export class ApiConnection {

  private readonly apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  getVehicleById(id: number, token: string): Observable<any> {

    const headers = new HttpHeaders({
      Authorization: `Bearer ${token}`
    });

    return this.http.get<any>(
      `${this.apiUrl}/vehicles/${id}`,
      { headers }
    );
  }
}