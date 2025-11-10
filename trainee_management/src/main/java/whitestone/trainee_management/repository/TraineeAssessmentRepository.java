package whitestone.trainee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import whitestone.trainee_management.models.TraineeAssessment;
import java.util.List;
import java.util.Optional;

@Repository
public interface TraineeAssessmentRepository extends JpaRepository<TraineeAssessment, String> {

    List<TraineeAssessment> findByDelFlag(String delFlag);

    Optional<TraineeAssessment> findByAssessmentIdAndDelFlag(String assessmentId, String delFlag);
   
    List<TraineeAssessment> findByUser_EmpidAndDelFlag(String empid, String delFlag);
    

    List<TraineeAssessment> findByUserEmpidAndDelFlag(String empid, String delFlag);
    
//    List<TraineeAssessment> findByUser_Userid(String traineeId);
}
