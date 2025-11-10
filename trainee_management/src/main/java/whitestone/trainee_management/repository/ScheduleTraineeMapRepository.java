package whitestone.trainee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import whitestone.trainee_management.models.ScheduleTraineeMap;


public interface ScheduleTraineeMapRepository extends JpaRepository<ScheduleTraineeMap, Long> {
	
	
}
