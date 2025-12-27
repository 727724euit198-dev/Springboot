package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService {

    MedicalRecord addMedicalRecord(MedicalRecord record);

    MedicalRecord updateMedicalRecord(Long id, MedicalRecord record);

    MedicalRecord getMedicalRecordById(Long id);

    List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId);

    List<MedicalRecord> getAllMedicalRecords();
}

