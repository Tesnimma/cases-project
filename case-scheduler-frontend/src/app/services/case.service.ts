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

export interface CourtCase {
  id: number;
  title: string;
  description: string;
  createdDate: string;
  court: Court;       
  classroom: Classroom; 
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
