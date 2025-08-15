package com.picosoft.casesScheduler.service;

import com.picosoft.casesScheduler.model.Appointment;

import java.util.List;

public interface AppointmentService {
    List<Appointment> getAllAppointments();
    Appointment createAppointment(Appointment appointment);
    Appointment getAppointmentById(Long id);
    void deleteAppointment(Long id);
}
