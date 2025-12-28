package com.healthcare.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.healthcare.management.entity.Doctor;
import com.healthcare.management.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public Doctor addDoctor(Doctor doctor) {
        doctor.setAvailable(true);
        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor updateAvailability(Long doctorId, boolean available) {
        Doctor doctor = getDoctorById(doctorId);
        doctor.setAvailable(available);
        return doctorRepository.save(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public List<Doctor> getAvailableDoctors() {
        return doctorRepository.findAll()
                .stream()
                .filter(Doctor::isAvailable)
                .toList();
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }
}
