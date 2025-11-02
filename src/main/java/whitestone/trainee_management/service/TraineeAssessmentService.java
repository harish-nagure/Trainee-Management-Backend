package whitestone.trainee_management.service;


import whitestone.trainee_management.models.TraineeAssessment;
import whitestone.trainee_management.repository.TraineeAssessmentRepository;
import whitestone.trainee_management.repository.UserRepository;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import whitestone.trainee_management.models.User;

import java.time.LocalDateTime;
import java.util.List;           // ✅ Correct import
import java.util.Optional;      // ✅ Correct import

@Service
public class TraineeAssessmentService {

    @Autowired
    private TraineeAssessmentRepository traineeAssessmentRepository;
    
    @Autowired
    private UserRepository userRepository;

    // Save Assessment (Draft or Final)
//    public TraineeAssessment saveAssessment(TraineeAssessment assessment) {
//        return traineeAssessmentRepository.save(assessment);
//    }
    @Transactional
    public String createAssessment(TraineeAssessment assessment, String traineeId) {
        Optional<User> userOpt = userRepository.findAll()
                .stream()
                .filter(u -> traineeId.equals(u.getTraineeId()))
                .findFirst();

        if (userOpt.isEmpty()) {
            return "Trainee not found for ID: " + traineeId;
        }

        assessment.setUser(userOpt.get());
        assessment.setCreatedAt(LocalDateTime.now());
        assessment.setUpdatedAt(LocalDateTime.now());
        assessment.setSubmittedAt(LocalDateTime.now());
        assessment.setDelFlag(false);

        traineeAssessmentRepository.save(assessment);
        return "Assessment submitted successfully for trainee: " + traineeId;
    }

//    // ✅ Get Assessments by Trainee Id
//    public List<TraineeAssessment> getAssessmentsByTraineeId(Long traineeId) {
//        return traineeAssessmentRepository.findByUserTraineeIdAndDelFlagFalse(traineeId);
//    }
//
//    // Get Single Assessment
//    public Optional<TraineeAssessment> getAssessmentById(Long id) {
//        return traineeAssessmentRepository.findByAssessmentIdAndDelFlagFalse(id);
//    }
}