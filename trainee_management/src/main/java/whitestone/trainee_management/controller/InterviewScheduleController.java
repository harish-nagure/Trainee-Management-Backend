package whitestone.trainee_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import whitestone.trainee_management.models.InterviewSchedule;
import whitestone.trainee_management.payload.ApiResponse;
import whitestone.trainee_management.service.InterviewScheduleService;

@RestController
@CrossOrigin(origins = "*")

@RequestMapping("/api/schedule")
public class InterviewScheduleController {

    @Autowired
    private InterviewScheduleService interviewScheduleService;

    // ✅ Create schedule
    @PostMapping("/create/{trainerId}")
    public ResponseEntity<?> createSchedule(@PathVariable String trainerId,
                                            @RequestBody InterviewSchedule schedule){
        Object result = interviewScheduleService.createSchedule(schedule, trainerId);
        return ResponseEntity.ok(
                new ApiResponse(200, true, "Schedule created successfully", result)
        );
    }

    // ✅ Assign trainees to schedule
    @PostMapping("/assign/{scheduleId}")
    public ResponseEntity<?> assignTrainees(@PathVariable Long scheduleId,
                                            @RequestBody List<String> empids){

        Object result = interviewScheduleService.assignTrainees(scheduleId,empids);
        return ResponseEntity.ok(
                new ApiResponse(200, true, "Trainees assigned successfully", result)
        );
    }

    // ✅ Get all schedules
    @GetMapping("/all")
    public ResponseEntity<?> getAllSchedules(){
        List<?> result = interviewScheduleService.getAllSchedules();
        return ResponseEntity.ok(
                new ApiResponse(200, true, "Schedules fetched successfully", result)
        );
    }
}
