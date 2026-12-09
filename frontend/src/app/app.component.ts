import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PatientService } from './patient.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
  activeTab = 'patients';
  patients: any[] = [];
  todayAppointments: any[] = [];
  consultations: any[] = [];
  searchText = '';
  message = '';
  errorMessage = '';

  patientForm: any = { name: '', gender: '', age: null, phone: '' };
  appointmentForm: any = {
    patientId: null,
    doctorName: '',
    appointmentDate: '',
    appointmentTime: ''
  };
  consultationForm: any = {
    appointmentId: null,
    bloodPressure: '',
    temperature: '',
    notes: ''
  };
  historyPatientId: number | null = null;
  selectedPatientName = '';

  constructor(private api: PatientService) {}

  ngOnInit(): void {
    this.loadPatients();
    this.loadTodayAppointments();
  }

  showMessage(text: string): void {
    this.message = text;
    this.errorMessage = '';
    setTimeout(() => this.message = '', 3500);
  }

  showError(error: any): void {
    this.errorMessage = error?.error?.message || 'Something went wrong. Check that the backend is running.';
    this.message = '';
  }

  loadPatients(): void {
    this.api.getPatients(this.searchText).subscribe({
      next: data => this.patients = data,
      error: error => this.showError(error)
    });
  }

  addPatient(): void {
    this.api.addPatient(this.patientForm).subscribe({
      next: () => {
        this.patientForm = { name: '', gender: '', age: null, phone: '' };
        this.loadPatients();
        this.showMessage('Patient registered successfully.');
      },
      error: error => this.showError(error)
    });
  }

  bookAppointment(): void {
    const data = {
      ...this.appointmentForm,
      patientId: Number(this.appointmentForm.patientId)
    };
    this.api.bookAppointment(data).subscribe({
      next: () => {
        this.appointmentForm = {
          patientId: null, doctorName: '', appointmentDate: '', appointmentTime: ''
        };
        this.loadTodayAppointments();
        this.showMessage('Appointment booked successfully.');
      },
      error: error => this.showError(error)
    });
  }

  loadTodayAppointments(): void {
    this.api.getTodayAppointments().subscribe({
      next: data => this.todayAppointments = data,
      error: error => this.showError(error)
    });
  }

  saveConsultation(): void {
    const data = {
      ...this.consultationForm,
      appointmentId: Number(this.consultationForm.appointmentId)
    };
    this.api.saveConsultation(data).subscribe({
      next: () => {
        this.consultationForm = {
          appointmentId: null, bloodPressure: '', temperature: '', notes: ''
        };
        this.loadTodayAppointments();
        this.showMessage('Consultation saved and marked completed.');
      },
      error: error => this.showError(error)
    });
  }

  loadHistory(): void {
    if (!this.historyPatientId) {
      this.consultations = [];
      this.selectedPatientName = '';
      return;
    }
    const patient = this.patients.find(p => p.id === Number(this.historyPatientId));
    this.selectedPatientName = patient ? patient.name : '';
    this.api.getConsultations(Number(this.historyPatientId)).subscribe({
      next: data => this.consultations = data,
      error: error => this.showError(error)
    });
  }

  patientName(patientId: number): string {
    return this.patients.find(p => p.id === patientId)?.name || `Patient #${patientId}`;
  }

  get pendingAppointments(): any[] {
    return this.todayAppointments.filter(a => a.status !== 'COMPLETED');
  }
}
