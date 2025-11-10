package whitestone.trainee_management.models;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // table name
public class User extends AuditModel {

    @Id
    @Column(length = 20)
    private String userid; // PRIMARY KEY

    @Column(length = 20, unique = true)
    private String empid;

    @Column(nullable = false)
    private String password;

    private String username;
    private String firstname;
    private String lastname;

    @Column(length = 150)
    private String emailid;

    @Column(length = 20)
    private String phonenumber;

    @Column(length = 20)
    private String role;  // trainee or manager

    @Column(length = 20)
    private String designation;

    
    @Column(length = 1)
    private String delFlag = "N";   


    // Getters and Setters
    public String getUserid() {
        return userid;
    }
    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getEmpid() {
        return empid;
    }
    public void setEmpid(String empid) {
        this.empid = empid;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstname() {
        return firstname;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmailid() {
        return emailid;
    }
    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }

    public String getPhonenumber() {
        return phonenumber;
    }
    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }

    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public boolean isDeleted() {
        return "Y".equalsIgnoreCase(this.delFlag);
    }

    public void markDeleted() {
        this.delFlag = "Y";
    }

    public void markActive() {
        this.delFlag = "N";
    }
}
