import { Component, OnInit } from '@angular/core';
import { CaseService, CourtCase } from '../services/case.service';
import { ClassroomService, Court } from '../services/classroom.service';

@Component({
  selector: 'app-cases',
  templateUrl: './cases.component.html',
})
export class CasesComponent implements OnInit {
  courtCases: CourtCase[] = [];
  addPopupVisible = false;
  newCase: any = {};
  courtOptions: Court[] = [];

  constructor(
    private caseService: CaseService,
    private classroomService: ClassroomService
  ) {}

  ngOnInit(): void {
    this.loadCases();
    this.loadCourts();
  }

loadCases(): void {
  this.caseService.getAllCases().subscribe({
    next: (cases) => {
      this.courtCases = cases.map(c => {
        // Extract only appointment objects (ignore numeric IDs)
        const appointmentObjects = Array.isArray(c.appointments)
          ? c.appointments.filter((a: any) => typeof a === 'object')
          : [];

        const firstAppointment: any = appointmentObjects.length > 0 ? appointmentObjects[0] : null;

        // Handle classroom data more robustly
        let classroom = null;
        if (firstAppointment?.classroom) {
          if (typeof firstAppointment.classroom === 'object') {
            classroom = firstAppointment.classroom;
          } else if (typeof firstAppointment.classroom === 'number') {
            // If classroom is just an ID, create a placeholder object
            classroom = { id: firstAppointment.classroom, name: `قاعة ${firstAppointment.classroom}` };
          }
        }

        // Also check if classroom is directly on the case
        if (!classroom && c.classroom) {
          if (typeof c.classroom === 'object') {
            classroom = c.classroom;
          } else if (typeof c.classroom === 'number') {
            classroom = { id: c.classroom, name: `قاعة ${c.classroom}` };
          }
        }

        // Handle court data similarly
        let court = null;
        if (firstAppointment?.court) {
          if (typeof firstAppointment.court === 'object') {
            court = firstAppointment.court;
          } else if (typeof firstAppointment.court === 'number') {
            court = { id: firstAppointment.court, name: `محكمة ${firstAppointment.court}` };
          }
        }

        if (!court && c.court) {
          if (typeof c.court === 'object') {
            court = c.court;
          } else if (typeof c.court === 'number') {
            court = { id: c.court, name: `محكمة ${c.court}` };
          }
        }

        return {
          ...c,
          court: court,
          classroom: classroom,
          createdDate: firstAppointment?.date || c.createdDate
        };
      });
    },
    error: (err) => {
      console.error('Error loading cases', err);
    }
  });
}

  loadCourts(): void {
    this.classroomService.getCourts().subscribe({
      next: (courts) => {
        this.courtOptions = courts;
      },
      error: (err) => {
        console.error('Error loading courts', err);
      }
    });
  }

  openAddPopup() {
    this.addPopupVisible = true;
    this.newCase = {};
  }

  closeAddPopup() {
    this.addPopupVisible = false;
  }

  submitNewCase() {
    this.caseService.createCase(this.newCase).subscribe({
      next: () => {
        this.loadCases();
        this.closeAddPopup();
      },
      error: (err) => {
        console.error('Error creating case', err);
      }
    });
  }
}
