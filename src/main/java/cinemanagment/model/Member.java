package cinemanagment.model;

public class Member {
	private int id;
	private String username;
	private String password;
	private int membershipLevel;

	public Member() {
	}

	// --- Getters và Setters ---
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getMembershipLevel() {
		return membershipLevel;
	}

	public void setMembershipLevel(int membershipLevel) {
		this.membershipLevel = membershipLevel;
	}

	public int getId() {
        return id;
    }

    // 🌟 ADD THIS SETTER METHOD TO FIX THE ERROR 🌟
    public void setId(int id) {
        this.id = id;
    }
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
