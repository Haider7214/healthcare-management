package com.healthcare.management.service;

import java.util.List;

import com.healthcare.management.entity.Patient;

public interface PatientService {

    Patient registerPatient(Patient patient);

    Patient updatePatient(Long id, Patient patient);

    Patient getPatientById(Long id);

    List<Patient> getAllPatients();

    void deletePatient(Long id);
}

