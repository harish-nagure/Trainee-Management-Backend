package whitestone.trainee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import whitestone.trainee_management.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    
    @Query("SELECT u FROM User u WHERE u.role = 'trainee' ORDER BY u.id DESC LIMIT 1")
    User findLatestTrainee();
}
