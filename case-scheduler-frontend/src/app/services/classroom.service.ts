import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

export interface Court {
  id: number;
  name: string;
  location?: string;
}

export interface Classroom {
  id: number;
  name: string;
  location?: string;
  available?: boolean;
}

@Injectable({ providedIn: 'root' })
export class ClassroomService {
  private apiUrl = `${environment.apiUrl}/api`;

  constructor(private http: HttpClient) {}

  getCourts(): Observable<Court[]> {
    return this.http.get<Court[]>(`${this.apiUrl}/courts`);
  }

 

  getClassroomsByCourtAndDate(courtName: string, date: string): Observable<Classroom[]> {
    return this.http.get<Classroom[]>(`${this.apiUrl}/classrooms/by-court-and-date?courtName=${courtName}&date=${date}`);
  }
}
