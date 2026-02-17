package model;

import java.time.LocalDate;

public class Doctor extends Person {
    private String licenseNumber;
    private String specialization;
    private String department;
    private boolean isAvailable;

    public Doctor(String id, String name, String email, String phone, LocalDate birthDate, String address) {
        super(id, name, email, phone, birthDate, address);
        this.licenseNumber = "";
        this.specialization = "";
        this.department = "";
        this.isAvailable = true;
    }

    public Doctor(String id, String name, String specialization) {
        super(id, name, "", "", LocalDate.now(), "");
        this.licenseNumber = "";
        this.specialization = specialization;
        this.department = "";
        this.isAvailable = true;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", department='" + department + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
