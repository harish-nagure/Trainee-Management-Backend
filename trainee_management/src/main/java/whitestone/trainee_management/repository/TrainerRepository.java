package whitestone.trainee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import whitestone.trainee_management.models.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
	
}

