package whitestone.trainee_management.controller;

import whitestone.trainee_management.models.TraineeAssessment;
import whitestone.trainee_management.service.TraineeAssessmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;   // ✅ Important
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assessments")
public class TraineeAssessmentController {

    @Autowired
    private TraineeAssessmentService traineeAssessmentService;
    
    @GetMapping("/")
   	public String welcome_1() {
   		return "Hiiiii Laxmi";
   	}

    // Save Assessment
    @PostMapping("/save/{traineeId}")
    public ResponseEntity<?> createAssessment(@RequestBody TraineeAssessment assessment,@PathVariable String traineeId) {
       String saved = traineeAssessmentService.createAssessment(assessment,traineeId);
        return ResponseEntity.ok(saved);
    }

//    // ✅ Get assessment list for one trainee
//    @GetMapping("/trainee/{traineeId}")
//    public ResponseEntity<?> getAssessmentsByTrainee(@PathVariable Long traineeId) {
//        List<TraineeAssessment> list = traineeAssessmentService.getAssessmentsByTraineeId(traineeId);
//        return ResponseEntity.ok(list);
//    }
//
//    // Get single assessment by assessmentId
//    @GetMapping("/{assessmentId}")
//    public ResponseEntity<?> getAssessmentById(@PathVariable Long assessmentId) {
//        return traineeAssessmentService.getAssessmentById(assessmentId)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
}