package cinemanagment.model;

public class SalesStaff {
	private int staffId;
    private String getSchedule; // Dùng String để đơn giản hóa lịch trình
    
    public SalesStaff() {}

    // --- Getters và Setters ---
    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }
    public String getGetSchedule() { return getSchedule; }
    public void setGetSchedule(String getSchedule) { this.getSchedule = getSchedule; }
}
