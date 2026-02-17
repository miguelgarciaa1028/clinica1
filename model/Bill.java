package model;

import java.time.LocalDate;

public class Bill {
    private String billId;
    private String patientId;
    private LocalDate billDate;
    private double subtotal;
    private double tax;
    private double total;
    private String status;
    private String paymentMethod;
    private String description;

    public Bill(String billId, String patientId) {
        this.billId = billId;
        this.patientId = patientId;
        this.billDate = LocalDate.now();
        this.subtotal = 0.0;
        this.tax = 0.0;
        this.total = 0.0;
        this.status = "Pending";
        this.paymentMethod = "";
        this.description = "";
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public void setBillDate(LocalDate billDate) {
        this.billDate = billDate;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
        calculateTotal();
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
        calculateTotal();
    }

    public double getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private void calculateTotal() {
        this.total = this.subtotal + this.tax;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId='" + billId + '\'' +
                ", patientId='" + patientId + '\'' +
                ", billDate=" + billDate +
                ", subtotal=" + subtotal +
                ", tax=" + tax +
                ", total=" + total +
                ", status='" + status + '\'' +
                '}';
    }
}
