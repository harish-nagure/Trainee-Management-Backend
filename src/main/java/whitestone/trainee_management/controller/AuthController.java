<<<<<<< HEAD
package whitestone.trainee_management.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import whitestone.trainee_management.models.User;
import whitestone.trainee_management.service.AuthService;
import java.util.Map;
import java.util.HashMap;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @GetMapping("/")
	public String welcome_1() {
		return "Hiiiii harish";
	}

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return authService.signup(user);
    }

    @PostMapping("/login")
//    public Object login(@RequestBody User loginRequest) {
//         User s = (User) authService.login(loginRequest.getEmail(), loginRequest.getPassword(), loginRequest.getTraineeId(), loginRequest.getRole());
//
//        if (s != null) {
//        	
//            return s;
//        }
//
//        // Response with redirection path based on role
//        Map<String, Object> response = new HashMap<>();
//        if (s.getRole().toLowerCase().equals("manager"))
//        {
//        	
//        	return "/manager-dashboard";
//        }
//            
//        else
//            return "/trainee-dashboard";
//    }
    
    public ResponseEntity<Map<String, Object>> login(@RequestBody User loginRequest, HttpServletRequest request) {
        Object result = authService.login(
                loginRequest.getEmail(),
                loginRequest.getPassword(),
                loginRequest.getTraineeId(),
                loginRequest.getRole()
        );

        Map<String, Object> response = new HashMap<>();

        if (result instanceof String) {
            String errorMsg = (String) result;

            response.put("status", 400);
            response.put("error", errorMsg);
            

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        User user = (User) result;

        response.put("status", 200);
        response.put("message", "Login successful");

        if (user.getRole().equalsIgnoreCase("manager")) {
            response.put("redirect", "/manager-dashboard");
        } else {
            response.put("redirect", "/trainee-dashboard");
        }

        return ResponseEntity.ok(response);
    }
}

=======
package whitestone.trainee_management.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import whitestone.trainee_management.models.User;
import whitestone.trainee_management.service.AuthService;
import java.util.Map;
import java.util.HashMap;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @GetMapping("/")
	public String welcome_1() {
		return "Hiiiii harish";
	}

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return authService.signup(user);
    }

    @PostMapping("/login")
//    public Object login(@RequestBody User loginRequest) {
//         User s = (User) authService.login(loginRequest.getEmail(), loginRequest.getPassword(), loginRequest.getTraineeId(), loginRequest.getRole());
//
//        if (s != null) {
//        	
//            return s;
//        }
//
//        // Response with redirection path based on role
//        Map<String, Object> response = new HashMap<>();
//        if (s.getRole().toLowerCase().equals("manager"))
//        {
//        	
//        	return "/manager-dashboard";
//        }
//            
//        else
//            return "/trainee-dashboard";
//    }
    
    public ResponseEntity<Map<String, Object>> login(@RequestBody User loginRequest, HttpServletRequest request) {
        Object result = authService.login(
                loginRequest.getEmail(),
                loginRequest.getPassword(),
                loginRequest.getTraineeId(),
                loginRequest.getRole()
        );

        Map<String, Object> response = new HashMap<>();

        if (result instanceof String) {
            String errorMsg = (String) result;

            response.put("status", 400);
            response.put("error", errorMsg);
            

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        User user = (User) result;

        response.put("status", 200);
        response.put("message", "Login successful");

        if (user.getRole().equalsIgnoreCase("manager")) {
            response.put("redirect", "/manager-dashboard");
        } else {
            response.put("redirect", "/trainee-dashboard");
        }

        return ResponseEntity.ok(response);
    }
}

>>>>>>> 5de0df57775f393991e810f029b992aaadd2b861
