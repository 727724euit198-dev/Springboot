package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Doctor;

public interface DoctorService {

    Doctor addDoctor(Doctor doctor);

    Doctor updateDoctor(Long id, Doctor doctor);

    Doctor getDoctorById(Long id);

    List<Doctor> getAllDoctors();

    Page<Doctor> getDoctorsWithPagination(int page, int size);

    void deleteDoctor(Long id);
}

