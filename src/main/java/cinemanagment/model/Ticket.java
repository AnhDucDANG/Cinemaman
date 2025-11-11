package cinemanagment.model;

import java.util.Date;

public class Ticket {
	private int id;
    private double price;
    private double tax;
    private Date soldDate;
    
    public Ticket() {}

    // --- Getters và Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }
    public Date getSoldDate() { return soldDate; }
    public void setSoldDate(Date soldDate) { this.soldDate = soldDate; }
}
