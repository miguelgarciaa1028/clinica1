package model;

import java.time.LocalDate;

public class Patient extends Person {
    private String medicalHistory;
    private String allergies;
    private String currentMedications;
    private String emergencyContact;

    public Patient(String id, String name, String email, String phone, LocalDate birthDate, String address) {
        super(id, name, email, phone, birthDate, address);
        this.medicalHistory = "";
        this.allergies = "";
        this.currentMedications = "";
        this.emergencyContact = "";
    }

    public Patient(String id, String name) {
        super(id, name, "", "", LocalDate.now(), "");
        this.medicalHistory = "";
        this.allergies = "";
        this.currentMedications = "";
        this.emergencyContact = "";
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getCurrentMedications() {
        return currentMedications;
    }

    public void setCurrentMedications(String currentMedications) {
        this.currentMedications = currentMedications;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", birthDate=" + birthDate +
                ", medicalHistory='" + medicalHistory + '\'' +
                ", allergies='" + allergies + '\'' +
                ", currentMedications='" + currentMedications + '\'' +
                ", emergencyContact='" + emergencyContact + '\'' +
                '}';
    }
}
