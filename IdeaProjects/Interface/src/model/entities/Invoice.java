package model.entities;

public class Invoice {
    private double basicPayment;
    private double tax;

    public Invoice() {
    }

    public Invoice(double basicPayment, Double tax){
        this.basicPayment = basicPayment;
        this.tax = tax;
    }

    public Double getTax() {
        return tax;
    }

    public void setTax(Double tax) {
        this.tax = tax;
    }

    public Double getBasicPayment() {
        return basicPayment;
    }

    public void setBasicPayment(Double basicPayment) {
        this.basicPayment = basicPayment;
    }
    public Double getTotalPayment() {
        return getBasicPayment() + getTax();
    }
}
