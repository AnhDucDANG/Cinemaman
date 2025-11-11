package cinemanagment.model;

public class Seat {
	private int seatId;
    private String seatNumber;
    private String type;
    private boolean isAvailable;
    
    public Seat() {}

    // --- Getters và Setters ---
    public int getSeatId() { return seatId; }
    public void setSeatId(int seatId) { this.seatId = seatId; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}
