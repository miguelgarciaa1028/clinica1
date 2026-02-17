package controller;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorController {
    private List<Doctor> doctors;
    private List<Specialist> specialists;
    private List<Consultation> consultations;

    public DoctorController() {
        this.doctors = new ArrayList<>();
        this.specialists = new ArrayList<>();
        this.consultations = new ArrayList<>();
    }

    public void registerDoctor(Doctor doctor) {
        doctors.add(doctor);
        System.out.println("Doctor registrado: " + doctor.getName());
    }

    public void registerSpecialist(Specialist specialist) {
        specialists.add(specialist);
        System.out.println("Especialista registrado: " + specialist.getName());
    }

    public void removeDoctor(String doctorId) {
        doctors.removeIf(d -> d.getId().equals(doctorId));
        System.out.println("Doctor removido.");
    }

    public Doctor getDoctor(String doctorId) {
        return doctors.stream().filter(d -> d.getId().equals(doctorId)).findFirst().orElse(null);
    }

    public Specialist getSpecialist(String specialistId) {
        return specialists.stream().filter(s -> s.getId().equals(specialistId)).findFirst().orElse(null);
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors);
    }

    public List<Specialist> getAllSpecialists() {
        return new ArrayList<>(specialists);
    }

    public List<Specialist> getSpecialistsByType(String specialization) {
        List<Specialist> result = new ArrayList<>();
        for (Specialist specialist : specialists) {
            if (specialist.getSpecialization().equalsIgnoreCase(specialization)) {
                result.add(specialist);
            }
        }
        return result;
    }

    public void scheduleConsultation(String consultationId, String patientId, String doctorId, String consultationType) {
        Consultation consultation = new Consultation(consultationId, patientId, doctorId, consultationType);
        consultations.add(consultation);
        System.out.println("Consulta programada para el paciente: " + patientId);
    }

    public void updateConsultationStatus(String consultationId, String status) {
        for (Consultation consultation : consultations) {
            if (consultation.getConsultationId().equals(consultationId)) {
                consultation.setStatus(status);
                System.out.println("Estado de la consulta actualizado a: " + status);
                return;
            }
        }
        System.out.println("Consulta no encontrada.");
    }

    public List<Consultation> getConsultationsByDoctor(String doctorId) {
        List<Consultation> result = new ArrayList<>();
        for (Consultation consultation : consultations) {
            if (consultation.getDoctorId().equals(doctorId)) {
                result.add(consultation);
            }
        }
        return result;
    }

    public List<Consultation> getConsultationsByPatient(String patientId) {
        List<Consultation> result = new ArrayList<>();
        for (Consultation consultation : consultations) {
            if (consultation.getPatientId().equals(patientId)) {
                result.add(consultation);
            }
        }
        return result;
    }

    public void setDoctorAvailability(String doctorId, boolean available) {
        Doctor doctor = getDoctor(doctorId);
        if (doctor != null) {
            doctor.setAvailable(available);
            System.out.println("Disponibilidad del doctor actualizada.");
        }
    }

    public void listDoctors() {
        System.out.println("\n=== Lista de Doctores ===");
        if (doctors.isEmpty()) {
            System.out.println("No hay doctores registrados.");
        } else {
            for (Doctor doctor : doctors) {
                System.out.println(doctor);
            }
        }
    }

    public void listSpecialists() {
        System.out.println("\n=== Lista de Especialistas ===");
        if (specialists.isEmpty()) {
            System.out.println("No hay especialistas registrados.");
        } else {
            for (Specialist specialist : specialists) {
                System.out.println(specialist);
            }
        }
    }

    public void listConsultations() {
        System.out.println("\n=== Lista de Consultas ===");
        if (consultations.isEmpty()) {
            System.out.println("No hay consultas programadas.");
        } else {
            for (Consultation consultation : consultations) {
                System.out.println(consultation);
            }
        }
    }
}
