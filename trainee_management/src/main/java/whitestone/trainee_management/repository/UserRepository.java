package whitestone.trainee_management.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import whitestone.trainee_management.models.User;

public interface UserRepository extends JpaRepository<User, String> {
	
	Optional<User> findByEmpidAndDelFlag(String traineeId, String delFlag);
	
	User findByEmpid(String empid);
	
	 List<User> findByDelFlag(String delFlag);
}

