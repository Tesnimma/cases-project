import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from 'src/environments/environment';
import { Observable } from 'rxjs';

export interface Court {
  id: number;
  name: string;
  location: string;
}

export interface Classroom {
  id: number;
  name: string;
  location: string;
}

export interface Appointment {
  id: number;
  court: Court | number;
  courtCase: number;
  classroom: Classroom | number;
  date: string;
  slot: string;
}

export interface CourtCase {
  id: number;
  title: string;
  description: string;
  createdDate: string;
  court?: Court | number;
  classroom?: Classroom | number;
  appointments?: (Appointment | number)[];
}




@Injectable({
  providedIn: 'root'
})
export class CaseService {
  private apiUrl = `${environment.apiUrl}/api/cases`;

  constructor(private http: HttpClient) {}

  getAllCases(): Observable<CourtCase[]> {
    return this.http.get<CourtCase[]>(this.apiUrl);
  }

  createCase(caseData: any): Observable<CourtCase> {
    return this.http.post<CourtCase>(this.apiUrl, caseData);
  }
}
