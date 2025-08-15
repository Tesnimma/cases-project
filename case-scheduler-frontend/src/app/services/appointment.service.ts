import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

export interface ClassroomAvailabilityDTO {
  id: number;
  name: string;
  location?: string;
  available: boolean;
  period?: string;
  cases?: any[];
}

export interface Appointment {
  id?: number;
  courtCaseId: number;
  courtName: string;
  date: string;
  slot: string;
  classroomId: number;
}

@Injectable({
  providedIn: 'root',
})
export class AppointmentService {
  private baseUrl = environment.apiUrl + '/api/appointments';
  private classroomsUrl = environment.apiUrl + '/api/classrooms/by-court-and-date';

  constructor(private http: HttpClient) {}

  getAvailableClassrooms(courtName: string, date: string, slot: string): Observable<ClassroomAvailabilityDTO[]> {
    return this.http.get<ClassroomAvailabilityDTO[]>(this.classroomsUrl, {
      params: {
        courtName: courtName,
        date: date,
        slot: slot
      }
    });
  }

  createAppointment(appointment: Appointment): Observable<Appointment> {
    return this.http.post<Appointment>(this.baseUrl, appointment);
  }
}
