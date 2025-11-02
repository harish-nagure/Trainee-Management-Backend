<<<<<<< HEAD
package whitestone.trainee_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import whitestone.trainee_management.models.User;
import whitestone.trainee_management.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	public String signup(User user) {
		if (userRepository.findByEmail(user.getEmail()) != null) {
			return "Email already exists";
		}

		if (user.getRole() == null
				|| !(user.getRole().equalsIgnoreCase("trainee") || user.getRole().equalsIgnoreCase("manager"))) {
			return "Invalid role. Only 'trainee' or 'manager' roles are allowed.";
		}

		if ("trainee".equalsIgnoreCase(user.getRole())) {
			if (user.getTraineeId() == null || user.getTraineeId().isBlank()) {
				user.setTraineeId(generateNextTraineeId());
			}
		} else {
			if (user.getTraineeId() == null || user.getTraineeId().isBlank()) {
				user.setTraineeId(generateNextManagerId());
			}
		}

		userRepository.save(user);
		return "User registered successfully";
	}

	

	private String generateNextTraineeId() {
		User latest = userRepository.findLatestTrainee();
		if (latest == null || latest.getTraineeId() == null) {
			return "TRN001";
		}
		String lastId = latest.getTraineeId().replace("TRN", "");
		int nextNum = Integer.parseInt(lastId) + 1;
		return String.format("TRN%03d", nextNum);
	}
	private String generateNextManagerId() {
		User latest = userRepository.findLatestManager();
		if (latest == null || latest.getTraineeId() == null) {
			return "MGR001";
		}
		String lastId = latest.getTraineeId().replace("MGR", "");
		int nextNum = Integer.parseInt(lastId) + 1;
		return String.format("MGR%03d", nextNum);
	}
	
	
	public Object login(String email, String password, String traineeId, String role) {
		User user = userRepository.findByEmail(email);
		if (user == null) {
	        System.out.println("User not found for email: " + email);
	        return "User not found for email: " + email;
	    }
		
		
	    if (!user.getPassword().equals(password)) {
	        System.out.println("Invalid password for email: " + email);
	        return "Invalid password for email: " + email;
	    }
	    
	    if (role.equalsIgnoreCase("trainee")) {
            if (traineeId == null || !traineeId.equalsIgnoreCase(user.getTraineeId())) {
                System.out.println("Invalid trainee ID for trainee: " + email);
                return "Invalid trainee ID for trainee: " + email;
            }
        }
	    
		return user;
	}
	
}
=======
package whitestone.trainee_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import whitestone.trainee_management.models.User;
import whitestone.trainee_management.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	public String signup(User user) {
		if (userRepository.findByEmail(user.getEmail()) != null) {
			return "Email already exists";
		}

		if (user.getRole() == null
				|| !(user.getRole().equalsIgnoreCase("trainee") || user.getRole().equalsIgnoreCase("manager"))) {
			return "Invalid role. Only 'trainee' or 'manager' roles are allowed.";
		}

		if ("trainee".equalsIgnoreCase(user.getRole())) {
			if (user.getTraineeId() == null || user.getTraineeId().isBlank()) {
				user.setTraineeId(generateNextTraineeId());
			}
		} else {
			user.setTraineeId(null);
		}

		userRepository.save(user);
		return "User registered successfully";
	}

	

	private String generateNextTraineeId() {
		User latest = userRepository.findLatestTrainee();

		if (latest == null || latest.getTraineeId() == null) {
			return "TRN001";
		}

		String lastId = latest.getTraineeId().replace("TRN", "");
		int nextNum = Integer.parseInt(lastId) + 1;

		return String.format("TRN%03d", nextNum);
	}
	
	public Object login(String email, String password, String traineeId, String role) {
		User user = userRepository.findByEmail(email);
		if (user == null) {
	        System.out.println("User not found for email: " + email);
	        return "User not found for email: " + email;
	    }
		
		
	    if (!user.getPassword().equals(password)) {
	        System.out.println("Invalid password for email: " + email);
	        return "Invalid password for email: " + email;
	    }
	    
	    if (role.equalsIgnoreCase("trainee")) {
            if (traineeId == null || !traineeId.equalsIgnoreCase(user.getTraineeId())) {
                System.out.println("Invalid trainee ID for trainee: " + email);
                return "Invalid trainee ID for trainee: " + email;
            }
        }
	    
		return user;
	}
	
}
>>>>>>> 5de0df57775f393991e810f029b992aaadd2b861
