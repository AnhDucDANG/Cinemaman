package cinemanagment.model;

public class Showtime {
	private int id;
    private String startTime;
    private int basePrice;
    private int baseProPrice; // Giá Pro/VIP
    
    public Showtime() {}

    // --- Getters và Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public int getBasePrice() { return basePrice; }
    public void setBasePrice(int basePrice) { this.basePrice = basePrice; }
    public int getBaseProPrice() { return baseProPrice; }
    public void setBaseProPrice(int baseProPrice) { this.baseProPrice = baseProPrice; }
}
