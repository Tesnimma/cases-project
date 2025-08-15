import { Component, OnInit } from '@angular/core';
import { ClassroomService } from '../services/classroom.service';

@Component({
  selector: 'app-classrooms',
  templateUrl: './classrooms.component.html',
  styleUrls: [],
})
export class ClassroomsComponent implements OnInit {
  courts: string[] = [];
  selectedCourt = '';
  selectedDate: Date = new Date();
  classrooms: any[] = [];

  constructor(private classroomService: ClassroomService) {}

  ngOnInit(): void {
    this.loadCourts();
  }

  private loadClassrooms(): void {
    if (this.selectedCourt && this.selectedDate)  {
      const dateStr = this.selectedDate
        ? this.selectedDate.toISOString().split('T')[0]
        : '';
      this.classroomService
        .getClassroomsByCourtAndDate(this.selectedCourt, dateStr)
        .subscribe((data) => {
          // Map backend 'available' to frontend 'isAvailable' and assign unique id
          this.classrooms = data.map((item, index) => ({
            ...item,
            isAvailable: item.available,
            id: index + 1
          }));
        });
    } 
  }

  onCourtChange(e: any): void {
    this.selectedCourt = e.value;
    this.loadClassrooms();
  }

  onDateChange(e: any): void {
    this.selectedDate = e.value;
    this.loadClassrooms();
  }

  loadCourts(): void {
    this.classroomService.getCourts().subscribe((data) => {
      this.courts = data.map((c) => c.name);
      if (this.courts.length > 0) {
        this.selectedCourt = this.courts[0];
        if (!this.selectedDate) {
          this.selectedDate = new Date();
        }
        this.loadClassrooms(); 
      }
    });
  }
}
