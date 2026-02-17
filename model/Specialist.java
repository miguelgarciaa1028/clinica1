package model;

import java.time.LocalDate;

public class Specialist extends Doctor {
    private String specialistType;
    private String certifications;
    private int yearsOfExperience;

    public Specialist(String id, String name, String specialization) {
        super(id, name, specialization);
        this.specialistType = specialization;
        this.certifications = "";
        this.yearsOfExperience = 0;
    }

    public Specialist(String id, String name, String email, String phone, LocalDate birthDate, String address, String specialization) {
        super(id, name, email, phone, birthDate, address);
        this.setSpecialization(specialization);
        this.specialistType = specialization;
        this.certifications = "";
        this.yearsOfExperience = 0;
    }

    public String getSpecialistType() {
        return specialistType;
    }

    public void setSpecialistType(String specialistType) {
        this.specialistType = specialistType;
    }

    public String getCertifications() {
        return certifications;
    }

    public void setCertifications(String certifications) {
        this.certifications = certifications;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public String toString() {
        return "Specialist{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", specialistType='" + specialistType + '\'' +
                ", yearsOfExperience=" + yearsOfExperience +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
