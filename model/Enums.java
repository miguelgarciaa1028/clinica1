package model;

public class Enums {
    
    public enum UserRole {
        DOCTOR,
        NURSE,
        RECEPTIONIST,
        ADMIN,
        PATIENT
    }

    public enum ConsultationStatus {
        SCHEDULED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }

    public enum OrderStatus {
        PENDING,
        PROCESSING,
        COMPLETED,
        CANCELLED
    }

    public enum PaymentStatus {
        PENDING,
        PAID,
        PARTIALLY_PAID,
        OVERDUE
    }

    public enum VisitStatus {
        SCHEDULED,
        COMPLETED,
        CANCELLED,
        NO_SHOW
    }

    public enum Specialization {
        CARDIOLOGY,
        DERMATOLOGY,
        ORTHOPEDICS,
        NEUROLOGY,
        PEDIATRICS,
        GENERAL_PRACTICE,
        PSYCHIATRY,
        EMERGENCY_MEDICINE
    }
}
