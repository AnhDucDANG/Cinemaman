package cinemanagment.model;

public class Manager {
	private int staffId;
    private int salary;
    private int authorityLevel;
    
    public Manager() {}

    // --- Getters và Setters ---
    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }
    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }
    public int getAuthorityLevel() { return authorityLevel; }
    public void setAuthorityLevel(int authorityLevel) { this.authorityLevel = authorityLevel; }
}
