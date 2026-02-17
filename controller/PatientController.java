package controller;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class PatientController {
    private List<Patient> patients;
    private List<ClinicalRecord> clinicalRecords;
    private List<ClinicalVisit> clinicalVisits;

    public PatientController() {
        this.patients = new ArrayList<>();
        this.clinicalRecords = new ArrayList<>();
        this.clinicalVisits = new ArrayList<>();
    }

    public void registerPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Paciente registrado: " + patient.getName());
    }

    public void removePatient(String patientId) {
        patients.removeIf(p -> p.getId().equals(patientId));
        System.out.println("Paciente removido.");
    }

    public Patient getPatient(String patientId) {
        return patients.stream().filter(p -> p.getId().equals(patientId)).findFirst().orElse(null);
    }

    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients);
    }

    public void updatePatient(Patient patient) {
        Patient existing = getPatient(patient.getId());
        if (existing != null) {
            existing.setName(patient.getName());
            existing.setEmail(patient.getEmail());
            existing.setPhone(patient.getPhone());
            existing.setMedicalHistory(patient.getMedicalHistory());
            existing.setAllergies(patient.getAllergies());
            existing.setCurrentMedications(patient.getCurrentMedications());
            System.out.println("Paciente actualizado: " + patient.getName());
        }
    }

    public void addClinicalRecord(String patientId, String doctorId, String diagnosis) {
        String recordId = "REC" + System.currentTimeMillis();
        ClinicalRecord record = new ClinicalRecord(recordId, patientId, doctorId);
        record.setDiagnosis(diagnosis);
        clinicalRecords.add(record);
        System.out.println("Registro clínico añadido para paciente: " + patientId);
    }

    public void addClinicalVisit(String patientId, String doctorId) {
        String visitId = "VIS" + System.currentTimeMillis();
        ClinicalVisit visit = new ClinicalVisit(visitId, patientId, doctorId);
        clinicalVisits.add(visit);
        System.out.println("Visita clínica registrada para paciente: " + patientId);
    }

    public List<ClinicalRecord> getPatientRecords(String patientId) {
        List<ClinicalRecord> records = new ArrayList<>();
        for (ClinicalRecord record : clinicalRecords) {
            if (record.getPatientId().equals(patientId)) {
                records.add(record);
            }
        }
        return records;
    }

    public List<ClinicalVisit> getPatientVisits(String patientId) {
        List<ClinicalVisit> visits = new ArrayList<>();
        for (ClinicalVisit visit : clinicalVisits) {
            if (visit.getPatientId().equals(patientId)) {
                visits.add(visit);
            }
        }
        return visits;
    }

    public void listPatients() {
        System.out.println("\n=== Lista de Pacientes ===");
        if (patients.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
        } else {
            for (Patient patient : patients) {
                System.out.println(patient);
            }
        }
    }

    public void listClinicalRecords() {
        System.out.println("\n=== Registros Clínicos ===");
        if (clinicalRecords.isEmpty()) {
            System.out.println("No hay registros clínicos.");
        } else {
            for (ClinicalRecord record : clinicalRecords) {
                System.out.println(record);
            }
        }
    }

    public void listClinicalVisits() {
        System.out.println("\n=== Visitas Clínicas ===");
        if (clinicalVisits.isEmpty()) {
            System.out.println("No hay visitas clínicas.");
        } else {
            for (ClinicalVisit visit : clinicalVisits) {
                System.out.println(visit);
            }
        }
    }
}
