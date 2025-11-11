package cinemanagment.model;

import java.util.Date;

public class Invoice {
	private int id;
    private double amount;
    private double discount;
    private Date date;
    
    public Invoice() {}

    // --- Getters và Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}
