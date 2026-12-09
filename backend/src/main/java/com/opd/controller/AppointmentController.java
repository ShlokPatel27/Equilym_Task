package com.opd.controller;

import com.opd.model.Appointment;
import com.opd.repository.AppointmentRepository;
import com.opd.repository.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    public AppointmentController(AppointmentRepository appointmentRepository,
                                 PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        if (appointment.getPatientId() == null
                || !patientRepository.existsById(appointment.getPatientId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please select a valid patient");
        }
        if (appointment.getDoctorName() == null || appointment.getDoctorName().isBlank()
                || appointment.getAppointmentDate() == null
                || appointment.getAppointmentTime() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor, date and time are required");
        }
        appointment.setStatus("BOOKED");
        return appointmentRepository.save(appointment);
    }

    @GetMapping("/today")
    public List<Appointment> getTodaysAppointments() {
        return appointmentRepository.findByAppointmentDateOrderByAppointmentTimeAsc(LocalDate.now());
    }

    @GetMapping("/patient/{patientId}")
    public List<Appointment> getPatientAppointments(@PathVariable Long patientId) {
        return appointmentRepository.findByPatientIdOrderByAppointmentDateDescAppointmentTimeDesc(patientId);
    }
}
