import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { CasesComponent } from './cases/cases.component';
import { ClassroomsComponent } from './classrooms/classrooms.component';
import { HearingComponent } from './hearing/hearing.component';

import { AppointmentCreationComponent } from './appointment/appointment-creation.component';

import { HomeComponent } from './home/home.component';

const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'cases', component: CasesComponent },
  { path: 'classrooms', component: ClassroomsComponent },
  { path: 'hearings', component: HearingComponent },
  { path: 'حجز-موعد', component: AppointmentCreationComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
