package com.healthcare.management.service;

import java.time.LocalDate;
import java.util.List;

import com.healthcare.management.entity.Appointment;

public interface AppointmentService {

    Appointment bookAppointment(Long patientId, Long doctorId, LocalDate date);

    Appointment cancelAppointment(Long appointmentId);

    Appointment completeAppointment(Long appointmentId);

    List<Appointment> getAppointmentsByPatient(Long patientId);

    List<Appointment> getAppointmentsByDoctor(Long doctorId);
}

