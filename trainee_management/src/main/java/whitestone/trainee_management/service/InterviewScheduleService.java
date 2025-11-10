package whitestone.trainee_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import whitestone.trainee_management.models.InterviewSchedule;
import whitestone.trainee_management.models.ScheduleTraineeMap;
//import whitestone.trainee_management.models.Trainer;
import whitestone.trainee_management.models.User;
import whitestone.trainee_management.repository.InterviewScheduleRepository;
import whitestone.trainee_management.repository.ScheduleTraineeMapRepository;
//import whitestone.trainee_management.repository.TrainerRepository;
import whitestone.trainee_management.repository.UserRepository;

@Service
public class InterviewScheduleService {

    @Autowired
    private InterviewScheduleRepository interviewScheduleRepository;

//    @Autowired
//    private TrainerRepository trainerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ScheduleTraineeMapRepository scheduleTraineeMapRepository;

    // Create Interview Schedule
//    public InterviewSchedule createSchedule(InterviewSchedule schedule, String trainerId){
//        User trainer = userRepository.findByEmpidAndDelFlag(trainerId,"N")
//                .orElseThrow(() -> new RuntimeException("Trainer Not Found"));
//        schedule.setTrainer(trainer);
//        return interviewScheduleRepository.save(schedule);
//    }
    
    public InterviewSchedule createSchedule(InterviewSchedule schedule, String trainerId) {
        User trainer = userRepository.findByEmpidAndDelFlag(trainerId, "N")
                .orElseThrow(() -> new RuntimeException("Trainer not found with ID: " + trainerId));
        schedule.setTrainer(trainer);
        return interviewScheduleRepository.save(schedule);
    }

    // Assign Trainees to Schedule
    public String assignTrainees(Long scheduleId, List<String> empids){
        InterviewSchedule schedule = interviewScheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("Schedule Not Found"));

        for(String empid : empids){
            User trainee = userRepository.findByEmpid(empid);

            if(trainee == null){
                throw new RuntimeException("Trainee Not Found with ID: " + empid);
            }

            ScheduleTraineeMap map = new ScheduleTraineeMap();
            map.setInterviewSchedule(schedule);
            map.setUser(trainee);
            scheduleTraineeMapRepository.save(map);
        }
        return "Trainees Assigned Successfully";
    }

    public List<InterviewSchedule> getAllSchedules(){
        return interviewScheduleRepository.findAll();
    }
    
}

