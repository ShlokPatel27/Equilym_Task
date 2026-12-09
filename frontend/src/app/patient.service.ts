import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../environments/environment';

@Injectable({ providedIn: 'root' })
export class PatientService {
  private baseUrl = environment.apiBaseUrl;

  constructor(private http: HttpClient) {}

  getPatients(search = ''): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/patients`, {
      params: search ? { search } : {}
    });
  }

  addPatient(patient: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/patients`, patient);
  }

  bookAppointment(appointment: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/appointments`, appointment);
  }

  getTodayAppointments(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/appointments/today`);
  }

  getPatientAppointments(patientId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/appointments/patient/${patientId}`);
  }

  saveConsultation(consultation: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/consultations`, consultation);
  }

  getConsultations(patientId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/consultations/patient/${patientId}`);
  }
}
