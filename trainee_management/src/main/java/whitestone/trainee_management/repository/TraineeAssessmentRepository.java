package whitestone.trainee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import whitestone.trainee_management.models.TraineeAssessment;

@Repository
public interface TraineeAssessmentRepository extends JpaRepository<TraineeAssessment, Long> {

    List<TraineeAssessment> findByDelFlagFalse();

    Optional<TraineeAssessment> findByAssessmentIdAndDelFlagFalse(Long assessmentId);

    // ✅ Correct way to fetch by traineeId through User relationship
    List<TraineeAssessment> findByUserTraineeIdAndDelFlagFalse(String traineeId);
}