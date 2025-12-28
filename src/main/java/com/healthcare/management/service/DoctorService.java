package com.healthcare.management.service;

import java.util.List;

import com.healthcare.management.entity.Doctor;

public interface DoctorService {

    Doctor addDoctor(Doctor doctor);

    Doctor updateAvailability(Long doctorId, boolean available);

    List<Doctor> getAllDoctors();

    List<Doctor> getAvailableDoctors();

    Doctor getDoctorById(Long id);
}

