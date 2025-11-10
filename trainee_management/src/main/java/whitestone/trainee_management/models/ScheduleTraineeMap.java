package whitestone.trainee_management.models;

import jakarta.persistence.*;

@Entity
@Table(name = "schedule_user_map")
public class ScheduleTraineeMap extends AuditModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to interview schedule
    @ManyToOne
    @JoinColumn(name = "schedule_id")
    private InterviewSchedule interviewSchedule;

    // Link to user (instead of trainee)
    @ManyToOne
    @JoinColumn(name = "user_empid", referencedColumnName = "empid")
    private User user;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public InterviewSchedule getInterviewSchedule() {
        return interviewSchedule;
    }

    public void setInterviewSchedule(InterviewSchedule interviewSchedule) {
        this.interviewSchedule = interviewSchedule;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
