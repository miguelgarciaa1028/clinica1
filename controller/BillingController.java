package controller;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class BillingController {
    private List<Bill> bills;
    private List<Order> orders;

    public BillingController() {
        this.bills = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    public void createBill(String patientId, double subtotal) {
        String billId = "BILL" + System.currentTimeMillis();
        Bill bill = new Bill(billId, patientId);
        bill.setSubtotal(subtotal);
        bill.setTax(subtotal * 0.16); // 16% tax
        bills.add(bill);
        System.out.println("Factura creada con ID: " + billId);
    }

    public void payBill(String billId) {
        Bill bill = getBill(billId);
        if (bill != null) {
            bill.setStatus("Paid");
            System.out.println("Factura pagada: " + billId);
        }
    }

    public Bill getBill(String billId) {
        return bills.stream().filter(b -> b.getBillId().equals(billId)).findFirst().orElse(null);
    }

    public List<Bill> getPatientBills(String patientId) {
        List<Bill> result = new ArrayList<>();
        for (Bill bill : bills) {
            if (bill.getPatientId().equals(patientId)) {
                result.add(bill);
            }
        }
        return result;
    }

    public void createOrder(String patientId, String doctorId) {
        String orderId = "ORD" + System.currentTimeMillis();
        Order order = new Order(orderId, patientId, doctorId);
        orders.add(order);
        System.out.println("Orden creada con ID: " + orderId);
    }

    public void addItemToOrder(String orderId, String item) {
        Order order = getOrder(orderId);
        if (order != null) {
            order.addItem(item);
            System.out.println("Item añadido a la orden: " + item);
        }
    }

    public Order getOrder(String orderId) {
        return orders.stream().filter(o -> o.getOrderId().equals(orderId)).findFirst().orElse(null);
    }

    public List<Order> getPatientOrders(String patientId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.getPatientId().equals(patientId)) {
                result.add(order);
            }
        }
        return result;
    }

    public void updateOrderStatus(String orderId, String status) {
        Order order = getOrder(orderId);
        if (order != null) {
            order.setStatus(status);
            System.out.println("Estado del orden actualizado a: " + status);
        }
    }

    public void listBills() {
        System.out.println("\n=== Lista de Facturas ===");
        if (bills.isEmpty()) {
            System.out.println("No hay facturas.");
        } else {
            for (Bill bill : bills) {
                System.out.println(bill);
            }
        }
    }

    public void listOrders() {
        System.out.println("\n=== Lista de Órdenes ===");
        if (orders.isEmpty()) {
            System.out.println("No hay órdenes.");
        } else {
            for (Order order : orders) {
                System.out.println(order);
            }
        }
    }
}
