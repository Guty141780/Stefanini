import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ApiResponse, Person } from '../models/person.model';
import { environment } from '../../environments/environment.development';

@Injectable({
  providedIn: 'root'
})
export class PersonService {

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  getAll(): Observable<ApiResponse<Person>> {
    return this.http.get<ApiResponse<Person>>(this.apiUrl);
  }

  getById(id: number): Observable<ApiResponse<Person>> {
    return this.http.get<ApiResponse<Person>>(`${this.apiUrl}/${id}`);
  }

  create(person: Person): Observable<ApiResponse<Person>> {
    return this.http.post<ApiResponse<Person>>(this.apiUrl, person);
  }

  update(id: number, person: Person): Observable<ApiResponse<Person>> {
    return this.http.put<ApiResponse<Person>>(`${this.apiUrl}/${id}`, person);
  }

  delete(id: number): Observable<ApiResponse<Person>> {
    return this.http.delete<ApiResponse<Person>>(`${this.apiUrl}/${id}`);
  }
}
