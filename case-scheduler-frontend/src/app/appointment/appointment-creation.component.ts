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
  courtsData: any[] = [];
  slots: string[] = ['صباحًا', 'مساءً'];
  availableClassrooms: ClassroomAvailabilityDTO[] = [];
  loadingClassrooms = false;
  errorMessage = '';
  successMessage = ''; // typed as string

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
      this.courtsData = data;
    });
  }

  onFormChanges(): void {
    this.appointmentForm.valueChanges.subscribe(() => {
      this.fetchAvailableClassrooms();
    });
  }

fetchAvailableClassrooms(): void {
  const { courtName, date, slot } = this.appointmentForm.value;
  if (courtName && date && slot) {
    // Find the selected court ID from the loaded courts
    const selectedCourt = this.courtsData.find(c => c.name === courtName);
    if (!selectedCourt) {
      this.availableClassrooms = [];
      return;
    }
    const courtId = selectedCourt.id;

    this.loadingClassrooms = true;
    const d = new Date(date);
    const dateStr = `${d.getFullYear()}-${(d.getMonth()+1).toString().padStart(2, '0')}-${d.getDate().toString().padStart(2, '0')}`;

    this.appointmentService.getAvailableClassrooms(courtId, dateStr, slot).subscribe({
      next: (data) => {
        this.availableClassrooms = data;
        this.loadingClassrooms = false;
      },
      error: () => {
        this.availableClassrooms = [];
        this.loadingClassrooms = false;
        this.errorMessage = 'فشل في تحميل القاعات.';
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
    this.successMessage = '';

    const appointment: Appointment = this.appointmentForm.value;

    this.appointmentService.createAppointment(appointment).subscribe({
      next: () => {
        this.successMessage = 'تم إنشاء الموعد بنجاح.';
        this.appointmentForm.reset({
          courtCaseId: '',
          courtName: '',
          date: '',
          slot: '',
          classroomId: ''
        });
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
