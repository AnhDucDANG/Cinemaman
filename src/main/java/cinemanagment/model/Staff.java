package cinemanagment.model;

public class Staff {
	private int staffId;
    private String name;
    private String role;
    private float salary;
    
    public Staff() {}

    // --- Getters và Setters ---
    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public float getSalary() { return salary; }
    public void setSalary(float salary) { this.salary = salary; }
}
