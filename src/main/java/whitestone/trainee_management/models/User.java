<<<<<<< HEAD
package whitestone.trainee_management.models;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String traineeId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role = "trainee"; // default role

    // ---- Getters & Setters ----
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTraineeId() {
        return traineeId;
    }
    public void setTraineeId(String traineeId) {
        this.traineeId = traineeId;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}
=======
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
>>>>>>> 5de0df57775f393991e810f029b992aaadd2b861
