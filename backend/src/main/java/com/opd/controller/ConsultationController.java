package com.opd.controller;

import com.opd.model.Appointment;
import com.opd.model.Consultation;
import com.opd.repository.AppointmentRepository;
import com.opd.repository.ConsultationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/consultations")
public class ConsultationController {
    private final ConsultationRepository consultationRepository;
    private final AppointmentRepository appointmentRepository;

    public ConsultationController(ConsultationRepository consultationRepository,
                                  AppointmentRepository appointmentRepository) {
        this.consultationRepository = consultationRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consultation completeConsultation(@RequestBody Consultation consultation) {
        if (consultation.getAppointmentId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Appointment is required");
        }

        Appointment appointment = appointmentRepository.findById(consultation.getAppointmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));

        if (consultationRepository.findByAppointmentId(appointment.getId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Consultation already exists for this appointment");
        }

        if (consultation.getBloodPressure() == null || consultation.getTemperature() == null
                || consultation.getNotes() == null || consultation.getNotes().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter both vitals and consultation notes");
        }

        consultation.setPatientId(appointment.getPatientId());
        consultation.setCompleted(true);
        appointment.setStatus("COMPLETED");
        appointmentRepository.save(appointment);

        return consultationRepository.save(consultation);
    }

    @GetMapping("/patient/{patientId}")
    public List<Consultation> getPatientConsultations(@PathVariable Long patientId) {
        return consultationRepository.findByPatientIdAndCompletedTrueOrderByConsultationDateDesc(patientId);
    }
}
