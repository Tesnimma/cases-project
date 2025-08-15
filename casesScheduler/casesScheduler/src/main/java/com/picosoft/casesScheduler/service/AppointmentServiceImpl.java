package com.picosoft.casesScheduler.service;

import com.picosoft.casesScheduler.model.Appointment;
import com.picosoft.casesScheduler.repository.AppointmentRepository;
import com.picosoft.casesScheduler.exception.AppointmentConflictException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    public Appointment createAppointment(Appointment appointment) {
        boolean exists = appointmentRepository.existsByClassroomAndDateAndSlot(
                appointment.getClassroom(),
                appointment.getDate(),
                appointment.getSlot()
        );
        if (exists) {
            throw new AppointmentConflictException("Classroom is already booked for the selected date and slot.");
        }
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment getAppointmentById(Long id) {
        Optional<Appointment> optionalAppointment = appointmentRepository.findById(id);
        return optionalAppointment.orElse(null);
    }

    @Override
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}
