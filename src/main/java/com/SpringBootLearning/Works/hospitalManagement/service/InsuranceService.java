package com.SpringBootLearning.Works.hospitalManagement.service;


import com.SpringBootLearning.Works.hospitalManagement.entity.Insurance;
import com.SpringBootLearning.Works.hospitalManagement.entity.Patient;
import com.SpringBootLearning.Works.hospitalManagement.repository.InsuranceRepository;
import com.SpringBootLearning.Works.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final  InsuranceRepository insuranceRepository;
    private final  PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found with id:"+patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient);



        return  patient;
    }

    @Transactional
    public Patient disaccociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id:"+patientId));

        patient.setInsurance(null);
        return  patient;
    }
}
