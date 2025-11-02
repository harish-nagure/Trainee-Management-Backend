<<<<<<< HEAD
package whitestone.trainee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import whitestone.trainee_management.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    

    @Query(value = "SELECT * FROM users WHERE role = 'trainee' AND trainee_id IS NOT NULL ORDER BY trainee_id DESC LIMIT 1", nativeQuery = true)
    User findLatestTrainee();
    
    @Query(value = "SELECT * FROM users WHERE role = 'manager' AND trainee_id IS NOT NULL ORDER BY trainee_id DESC LIMIT 1", nativeQuery = true)
    User findLatestManager();
    
}
=======
package whitestone.trainee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import whitestone.trainee_management.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    
    @Query("SELECT u FROM User u WHERE u.role = 'trainee' ORDER BY u.id DESC LIMIT 1")
    User findLatestTrainee();
}
>>>>>>> 5de0df57775f393991e810f029b992aaadd2b861
