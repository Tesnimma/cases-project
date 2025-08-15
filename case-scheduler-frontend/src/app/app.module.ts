import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';

import { AppComponent } from './app.component';
import { MatGridListModule } from '@angular/material/grid-list';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { DxDataGridModule, DxCheckBoxModule } from 'devextreme-angular';
import { CaseService } from './app.service';
import { DxButtonModule } from 'devextreme-angular/ui/button';
import { DxPopupModule } from 'devextreme-angular/ui/popup';
import { DxFormModule } from 'devextreme-angular/ui/form';
import { DxSelectBoxModule } from 'devextreme-angular/ui/select-box';
import { DxTextBoxModule } from 'devextreme-angular/ui/text-box';
import { DxTextAreaModule } from 'devextreme-angular/ui/text-area';
import { DxDateBoxModule } from 'devextreme-angular/ui/date-box';
import { NavigationComponent } from './navigation/navigation.component';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatListModule } from '@angular/material/list';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { HeaderComponent } from './header/header.component';

import { HearingComponent } from './hearing/hearing.component';
import { CasesComponent } from './cases/cases.component';
import { ClassroomsComponent } from './classrooms/classrooms.component';
import { FooterComponent } from './footer/footer.component';

import { AppRoutingModule } from './app-routing.module';

import { ReactiveFormsModule } from '@angular/forms';
import { AppointmentCreationComponent } from './appointment/appointment-creation.component';

@NgModule({
  declarations: [
    AppComponent,
    CasesComponent,
    NavigationComponent,
    HeaderComponent,
    HearingComponent,
    ClassroomsComponent,
    FooterComponent,
    AppointmentCreationComponent
  ],
  imports: [
    AppRoutingModule,
    BrowserAnimationsModule,
    MatSidenavModule,
    MatListModule,
    BrowserModule,
    HttpClientModule,
    ReactiveFormsModule,
    MatGridListModule,
    MatTableModule,
    MatPaginatorModule,
    DxDataGridModule,
    DxCheckBoxModule,
    DxButtonModule,
    DxPopupModule,
    DxFormModule,
    DxSelectBoxModule,
    DxTextBoxModule,
    DxTextAreaModule,
    DxDateBoxModule,
  ],
  providers: [CaseService],
  bootstrap: [AppComponent],
})
export class AppModule {}
