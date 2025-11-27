package com.SpringBootLearning.Works.hospitalManagement;

import com.SpringBootLearning.Works.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.SpringBootLearning.Works.hospitalManagement.entity.Patient;
import com.SpringBootLearning.Works.hospitalManagement.entity.type.BloodGroupType;
import com.SpringBootLearning.Works.hospitalManagement.repository.PatientRepository;
import com.SpringBootLearning.Works.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private  PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){

      List<Patient> patientList =  patientRepository.findAllPatientWithAppointment();
      System.out.println(patientList);

    }
@Test
    public  void testTransactionMethods() {
//        Patient patient = patientService.getPatientById(1L);
//        Patient patient = patientRepository.findByName("Diya Patel");
//
//   List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1988, 3, 15),
//   "diya.patel@example.com");
//    List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1990, 5, 10));

    Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(1,2, Sort.by("name")));
    for (Patient patient : patientList) {
        System.out.println(patient);
    }
//List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//    for(Object[] objects: bloodGroupList){
//        System.out.println(objects[0] +""+ objects[1]);
//    }
//    int rowsUpdated = patientRepository.updateNameWithId("MahendraSingh", 1L);
//    System.out.println(rowsUpdated);
//
//    List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//    for(BloodGroupCountResponseEntity bloodGroupCountResponse: bloodGroupList){
//        System.out.println(bloodGroupCountResponse);
//    }


}


}


