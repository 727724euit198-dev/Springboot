package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Patient;

public interface PatientService {

    Patient addPatient(Patient patient);

    Patient updatePatient(Long id, Patient patient);

    Patient getPatientById(Long id);

    List<Patient> getAllPatients();
}

