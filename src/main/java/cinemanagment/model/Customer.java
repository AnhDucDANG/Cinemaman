package cinemanagment.model;

public class Customer {
	private int id;
    private String name;
    private String dob; // date string
    private String address;
    private String phone;
    private String email;
    private String note;
    private String role; // Mặc dù chỉ là Khách hàng, vẫn giữ thuộc tính role như trong sơ đồ
    
    public Customer() {}

    // --- Getters và Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
