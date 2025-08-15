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
        this.courtCases = cases;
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
