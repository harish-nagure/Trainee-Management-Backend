package whitestone.trainee_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import whitestone.trainee_management.models.User;
import whitestone.trainee_management.repository.UserRepository;
import whitestone.trainee_management.payload.ApiResponse;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Create User
    public ApiResponse createUser(User user) {
        userRepository.save(user);
        return new ApiResponse(200, true, "User created successfully", user);
    }

    // Get All Users
    public ApiResponse getAllUsers() {
        List<User> users = userRepository.findByDelFlag("N");
        return new ApiResponse(200, true, "Users fetched successfully", users);
    }

    // Get User by ID
    public ApiResponse getUser(String userid) {
        User user = userRepository.findByEmpidAndDelFlag(userid,"N").orElse(null);
        if(user == null) {
            return new ApiResponse(404, false, "User not found", null);
        }
        return new ApiResponse(200, true, "User fetched successfully", user);
    }
}
