package whitestone.trainee_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import whitestone.trainee_management.models.Trainer;
import whitestone.trainee_management.repository.TrainerRepository;

@Service
public class TrainerService {

    @Autowired
    private TrainerRepository trainerRepository;

    public Trainer addTrainer(Trainer trainer){
        return trainerRepository.save(trainer);
    }

    public List<Trainer> getAllTrainers(){
        return trainerRepository.findAll();
    }
}

