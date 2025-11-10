package whitestone.trainee_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import whitestone.trainee_management.models.User;
import whitestone.trainee_management.payload.ApiResponse;
import whitestone.trainee_management.service.TraineeAssessmentService;
import whitestone.trainee_management.service.UserService;

@RestController

@CrossOrigin(origins = "*")
@RequestMapping("/api/users")

public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private TraineeAssessmentService service;

    @PostMapping("/create")
    public ApiResponse createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/all")
    public ApiResponse getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userid}")
    public ApiResponse getUserById(@PathVariable String userid) {
        return userService.getUser(userid);
    }
    @GetMapping("/summary")
    public ApiResponse getSummary() {
        return service.getTraineeSummary();
    }
}
