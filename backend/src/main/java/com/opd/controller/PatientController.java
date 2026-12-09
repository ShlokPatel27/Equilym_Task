package com.opd.controller;

import com.opd.model.Patient;
import com.opd.repository.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientRepository patientRepository;

    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Patient addPatient(@RequestBody Patient patient) {
        if (patient.getName() == null || patient.getName().isBlank()
                || patient.getPhone() == null || patient.getPhone().isBlank()
                || patient.getAge() == null || patient.getAge() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name, valid age and phone are required");
        }
        return patientRepository.save(patient);
    }

    @GetMapping
    public List<Patient> getPatients(@RequestParam(required = false) String search) {
        if (search == null || search.isBlank()) {
            return patientRepository.findAll();
        }
        return patientRepository.findByNameContainingIgnoreCaseOrPhoneContaining(search, search);
    }
}
