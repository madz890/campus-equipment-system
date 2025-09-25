package edu.cit.sambrana.aarontimothy.campusequipmentloan.dto;

public class UserRegistrationRequest {
    private String username;
    private String email;
    private String password;
    private String studentNo;
    private String name;

    public UserRegistrationRequest() {}

    public UserRegistrationRequest(String username, String email, String password, String studentNo, String name) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.studentNo = studentNo;
        this.name = name;
    }

    // Getters & Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
