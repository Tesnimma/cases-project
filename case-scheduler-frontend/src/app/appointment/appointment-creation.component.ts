import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { locale, loadMessages, formatMessage } from 'devextreme/localization';
import { AppointmentService, ClassroomAvailabilityDTO, Appointment } from '../services/appointment.service';
import { ClassroomService } from '../services/classroom.service';

loadMessages({
  ar: {
    "dxCalendar-todayButtonText": "اليوم",
    "dxCalendar-ariaWidgetName": "التقويم",
    "dxDateBox-simulatedDataPickerTitleTime": "اختيار الوقت",
    "dxDateBox-simulatedDataPickerTitleDate": "اختيار التاريخ",
    "dxDateBox-simulatedDataPickerTitleDateTime": "اختيار التاريخ والوقت",
    "dxDateBox-validation-datetime": "يجب أن يكون التاريخ والوقت صالحين",
    "dxDateBox-validation-date": "يجب أن يكون التاريخ صالحًا",
    "dxDateBox-validation-time": "يجب أن يكون الوقت صالحًا",
    "dxDateBox-displayFormat": "dd/MM/yyyy",
    "dxDateBox-placeholder": "اختر التاريخ"
  }
});
locale('ar');

@Component({
  selector: 'app-appointment-creation',
  templateUrl: './appointment-creation.component.html',
  styleUrls: ['./appointment-creation.component.scss']
})
export class AppointmentCreationComponent implements OnInit {
  appointmentForm: FormGroup;
  courts: string[] = [];
  slots: string[] = ['صباحًا', 'مساءً'];
  availableClassrooms: ClassroomAvailabilityDTO[] = [];
  loadingClassrooms = false;
  errorMessage = '';
successMessage: any;

  constructor(
    private fb: FormBuilder,
    private appointmentService: AppointmentService,
    private classroomService: ClassroomService
  ) {
    this.appointmentForm = this.fb.group({
      courtCaseId: ['', Validators.required],
      courtName: ['', Validators.required],
      date: ['', Validators.required],
      slot: ['', Validators.required],
      classroomId: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.loadCourts();
    this.onFormChanges();
  }

  loadCourts(): void {
    this.classroomService.getCourts().subscribe((data) => {
      this.courts = data.map(c => c.name);
    });
  }

  onFormChanges(): void {
    this.appointmentForm.get('courtName')?.valueChanges.subscribe(() => {
      this.fetchAvailableClassrooms();
    });
    this.appointmentForm.get('date')?.valueChanges.subscribe(() => {
      this.fetchAvailableClassrooms();
    });
    this.appointmentForm.get('slot')?.valueChanges.subscribe(() => {
      this.fetchAvailableClassrooms();
    });
  }

  fetchAvailableClassrooms(): void {
    const courtName = this.appointmentForm.get('courtName')?.value;
    const date = this.appointmentForm.get('date')?.value;
    const slot = this.appointmentForm.get('slot')?.value;
    if (courtName && date && slot) {
      this.loadingClassrooms = true;
      const dateStr = new Date(date).toISOString().split('T')[0];
      this.appointmentService.getAvailableClassrooms(courtName, dateStr, slot).subscribe({
        next: (data) => {
          this.availableClassrooms = data;
          this.loadingClassrooms = false;
        },
        error: () => {
          this.availableClassrooms = [];
          this.loadingClassrooms = false;
        }
      });
    } else {
      this.availableClassrooms = [];
    }
  }

onSubmit(): void {
  if (this.appointmentForm.invalid) {
    return;
  }

  this.errorMessage = '';
  this.successMessage = ''; // Added variable to store success feedback

  const appointment: Appointment = this.appointmentForm.value;

  this.appointmentService.createAppointment(appointment).subscribe({
    next: () => {
      this.successMessage = 'تم إنشاء الموعد بنجاح.'; // Show success in UI
      this.appointmentForm.reset();
      this.availableClassrooms = [];
    },
    error: (err) => {
      if (err.status === 409) {
        this.errorMessage = 'القاعة المختارة محجوزة بالفعل في هذا التاريخ والفترة. يرجى اختيار أخرى.';
      } else {
        this.errorMessage = 'حدث خطأ أثناء إنشاء الموعد.';
      }
    }
  });
}

}
