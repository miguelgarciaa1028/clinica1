package view;

import controller.*;
import model.*;
import java.time.LocalDate;
import java.util.Scanner;

public class ClinicView {
    private PatientController patientController;
    private DoctorController doctorController;
    private BillingController billingController;
    private Scanner scanner;

    public ClinicView() {
        this.patientController = new PatientController();
        this.doctorController = new DoctorController();
        this.billingController = new BillingController();
        this.scanner = new Scanner(System.in);
    }

    public void displayMainMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n======= SISTEMA DE CLINICA =======");
            System.out.println("1. Gestión de Pacientes");
            System.out.println("2. Gestión de Doctores");
            System.out.println("3. Gestión de Facturas y Órdenes");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    displayPatientMenu();
                    break;
                case 2:
                    displayDoctorMenu();
                    break;
                case 3:
                    displayBillingMenu();
                    break;
                case 4:
                    running = false;
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void displayPatientMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Menú de Pacientes ---");
            System.out.println("1. Registrar Paciente");
            System.out.println("2. Listar Pacientes");
            System.out.println("3. Agregar Visita Clínica");
            System.out.println("4. Agregar Registro Clínico");
            System.out.println("5. Listar Registros Clínicos");
            System.out.println("6. Volver");
            System.out.print("Seleccione una opción: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    patientController.listPatients();
                    break;
                case 3:
                    addClinicalVisit();
                    break;
                case 4:
                    addClinicalRecord();
                    break;
                case 5:
                    patientController.listClinicalRecords();
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void displayDoctorMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Menú de Doctores ---");
            System.out.println("1. Registrar Doctor");
            System.out.println("2. Registrar Especialista");
            System.out.println("3. Listar Doctores");
            System.out.println("4. Listar Especialistas");
            System.out.println("5. Programar Consulta");
            System.out.println("6. Listar Consultas");
            System.out.println("7. Volver");
            System.out.print("Seleccione una opción: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    registerDoctor();
                    break;
                case 2:
                    registerSpecialist();
                    break;
                case 3:
                    doctorController.listDoctors();
                    break;
                case 4:
                    doctorController.listSpecialists();
                    break;
                case 5:
                    scheduleConsultation();
                    break;
                case 6:
                    doctorController.listConsultations();
                    break;
                case 7:
                    running = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void displayBillingMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Menú de Facturación ---");
            System.out.println("1. Crear Factura");
            System.out.println("2. Crear Orden");
            System.out.println("3. Listar Facturas");
            System.out.println("4. Listar Órdenes");
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    createBill();
                    break;
                case 2:
                    createOrder();
                    break;
                case 3:
                    billingController.listBills();
                    break;
                case 4:
                    billingController.listOrders();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void registerPatient() {
        System.out.print("ID del Paciente: ");
        String id = scanner.nextLine();
        System.out.print("Nombre del Paciente: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Teléfono: ");
        String phone = scanner.nextLine();
        
        Patient patient = new Patient(id, name, email, phone, LocalDate.now(), "");
        patientController.registerPatient(patient);
    }

    private void addClinicalVisit() {
        System.out.print("ID del Paciente: ");
        String patientId = scanner.nextLine();
        System.out.print("ID del Doctor: ");
        String doctorId = scanner.nextLine();
        
        patientController.addClinicalVisit(patientId, doctorId);
    }

    private void addClinicalRecord() {
        System.out.print("ID del Paciente: ");
        String patientId = scanner.nextLine();
        System.out.print("ID del Doctor: ");
        String doctorId = scanner.nextLine();
        System.out.print("Diagnóstico: ");
        String diagnosis = scanner.nextLine();
        
        patientController.addClinicalRecord(patientId, doctorId, diagnosis);
    }

    private void registerDoctor() {
        System.out.print("ID del Doctor: ");
        String id = scanner.nextLine();
        System.out.print("Nombre del Doctor: ");
        String name = scanner.nextLine();
        System.out.print("Especialización: ");
        String specialization = scanner.nextLine();
        
        Doctor doctor = new Doctor(id, name, specialization);
        doctorController.registerDoctor(doctor);
    }

    private void registerSpecialist() {
        System.out.print("ID del Especialista: ");
        String id = scanner.nextLine();
        System.out.print("Nombre del Especialista: ");
        String name = scanner.nextLine();
        System.out.print("Tipo de Especialización: ");
        String specialization = scanner.nextLine();
        
        Specialist specialist = new Specialist(id, name, specialization);
        doctorController.registerSpecialist(specialist);
    }

    private void scheduleConsultation() {
        System.out.print("ID de la Consulta: ");
        String consultationId = scanner.nextLine();
        System.out.print("ID del Paciente: ");
        String patientId = scanner.nextLine();
        System.out.print("ID del Doctor: ");
        String doctorId = scanner.nextLine();
        System.out.print("Tipo de Consulta: ");
        String type = scanner.nextLine();
        
        doctorController.scheduleConsultation(consultationId, patientId, doctorId, type);
    }

    private void createBill() {
        System.out.print("ID del Paciente: ");
        String patientId = scanner.nextLine();
        System.out.print("Subtotal: ");
        double subtotal = scanner.nextDouble();
        scanner.nextLine();
        
        billingController.createBill(patientId, subtotal);
    }

    private void createOrder() {
        System.out.print("ID del Paciente: ");
        String patientId = scanner.nextLine();
        System.out.print("ID del Doctor: ");
        String doctorId = scanner.nextLine();
        
        billingController.createOrder(patientId, doctorId);
    }

    public PatientController getPatientController() {
        return patientController;
    }

    public DoctorController getDoctorController() {
        return doctorController;
    }

    public BillingController getBillingController() {
        return billingController;
    }
}
