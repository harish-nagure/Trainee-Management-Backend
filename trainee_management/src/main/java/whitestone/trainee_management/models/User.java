package whitestone.trainee_management.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String traineeId;
    private String password;
    private String role = "trainee"; 

    // ---- Getters ----
    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getTraineeId() {
        return traineeId;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    // ---- Setters ----
    public void setId(Long id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTraineeId(String traineeId) {
        this.traineeId = traineeId;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
