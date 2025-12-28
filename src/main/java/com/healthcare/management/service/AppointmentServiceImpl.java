package com.healthcare.management.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.healthcare.management.entity.Appointment;
import com.healthcare.management.entity.Doctor;
import com.healthcare.management.entity.Patient;
import com.healthcare.management.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PatientService patientService,
                                  DoctorService doctorService) {
        this.appointmentRepository = appointmentRepository;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    @Override
    public Appointment bookAppointment(Long patientId, Long doctorId, LocalDate date) {

        Doctor doctor = doctorService.getDoctorById(doctorId);

        if (!doctor.isAvailable()) {
            throw new RuntimeException("Doctor is not available");
        }

        Patient patient = patientService.getPatientById(patientId);

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(date);
        appointment.setStatus("BOOKED");

        doctorService.updateAvailability(doctorId, false);

        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment cancelAppointment(Long appointmentId) {
        Appointment appointment = getAppointment(appointmentId);
        appointment.setStatus("CANCELLED");
        doctorService.updateAvailability(appointment.getDoctor().getId(), true);
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment completeAppointment(Long appointmentId) {
        Appointment appointment = getAppointment(appointmentId);
        appointment.setStatus("COMPLETED");
        doctorService.updateAvailability(appointment.getDoctor().getId(), true);
        return appointmentRepository.save(appointment);
    }

    private Appointment getAppointment(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findAll()
                .stream()
                .filter(a -> a.getPatient().getId().equals(patientId))
                .toList();
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findAll()
                .stream()
                .filter(a -> a.getDoctor().getId().equals(doctorId))
                .toList();
    }
}

