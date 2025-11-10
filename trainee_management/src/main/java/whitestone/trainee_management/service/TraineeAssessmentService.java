package whitestone.trainee_management.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import whitestone.trainee_management.models.TraineeAssessment;
import whitestone.trainee_management.payload.ApiResponse;
import whitestone.trainee_management.repository.TraineeAssessmentRepository;
import whitestone.trainee_management.repository.UserRepository;
//import whitestone.trainee_management.models.TraineeSummary;
import whitestone.trainee_management.models.User;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TraineeAssessmentService {

	@Autowired
	private TraineeAssessmentRepository assessmentRepo;

	@Autowired
	private UserRepository userRepo;

	public ApiResponse createAssessment(TraineeAssessment assessment, String empId) {
		System.out.print("sfgdsf " + assessment + " " + empId);
		return userRepo.findByEmpidAndDelFlag(empId, "N").map(user -> {

			assessment.setAssessmentId("ASM-" + UUID.randomUUID().toString().substring(0, 6));
			assessment.setUser(user);
			assessment.setCreatedAt(LocalDateTime.now());
			assessment.setUpdatedAt(LocalDateTime.now());
			assessment.setCurrentStep(assessment.getCurrentStep() + 1);
			assessment.markActive();

			assessmentRepo.save(assessment);
			return new ApiResponse(200, true, "Assessment Created Successfully", assessment);

		}).orElse(new ApiResponse(404, false, "Trainee Not Found", null));
	}

	public ApiResponse getAllAssessments() {
		List<TraineeAssessment> list = assessmentRepo.findByDelFlag("N");

		return new ApiResponse(200, true, "Data Fetched", list);
	}

//    public ApiResponse getAssessmentByEmpId(String id) {
//        Optional<TraineeAssessment> data = assessmentRepo.findByUser_EmpidAndDelFlag(id, "N");
//        return data.isPresent() ?
//                new ApiResponse(200, true, "Assessment Found", data.get()) :
//                new ApiResponse(404, false, "Assessment Not Found", null);
//    }

	public ApiResponse getAssessmentByEmpId(String empId) {
		List<TraineeAssessment> assessments = assessmentRepo.findByUser_EmpidAndDelFlag(empId, "N");

		if (assessments.isEmpty()) {
			return new ApiResponse(404, false, "No Assessments Found", null);
		}

		return new ApiResponse(200, true, "Assessments Found", assessments);
	}

	
	//summary for dashboard  imp
	public ApiResponse getTraineeSummary() {

	    // Fetch all active users (trainees)
	    List<User> users = userRepo.findByDelFlag("N");

	    // Fetch all active assessments
	    List<TraineeAssessment> assessments = assessmentRepo.findByDelFlag("N");

	    if (users.isEmpty()) {
	        return new ApiResponse(404, false, "No Trainees Found", null);
	    }

	    List<Map<String, Object>> summaryList = new ArrayList<>();

	    for (User user : users) {
	    	
	        TraineeAssessment latest = null;
	        for (TraineeAssessment a : assessments) {
	            if (a.getUser() != null && a.getUser().getEmpid().equals(user.getEmpid())) {
	                if (latest == null || (a.getUpdatedAt() != null && a.getUpdatedAt().isAfter(latest.getUpdatedAt()))) {
	                    latest = a;
	                }
	            }
	        }

	        // Prepare summary map (handle null safely)
	        Map<String, Object> summary = new HashMap<>();
	        summary.put("traineeId", user.getEmpid());
	        summary.put("name", user.getFirstname() + " " + user.getLastname());
	        summary.put("email", user.getEmailid());
	        summary.put("currentStep", latest != null ? "Step " + latest.getCurrentStep() : "No Assessment Yet");
	        summary.put("completionPercentage", latest != null ? latest.getPercentage() : 0);
	        summary.put("status", latest == null ? "not-started" :
	                (latest.getCurrentStep() < 4 ? "in-progress" : "completed"));
	        summary.put("lastAssessmentDate", latest != null && latest.getAssessmentDate() != null
	                ? latest.getAssessmentDate().toString() : "N/A");
	        summary.put("lastAssessmentScore", latest != null ? latest.getPercentage() : null);

	        summaryList.add(summary);
	    }

	    return new ApiResponse(200, true, "Trainee Summary List Fetched", summaryList);
	}

	
	
	public ApiResponse updateAssessment(String id, TraineeAssessment request) {
		Optional<TraineeAssessment> existing = assessmentRepo.findByAssessmentIdAndDelFlag(id, "N");

		if (existing.isEmpty())
			return new ApiResponse(404, false, "Assessment Not Found", null);

		TraineeAssessment a = existing.get();
		a.setAssessmentType(request.getAssessmentType());
		a.setAssessmentDate(request.getAssessmentDate());
		a.setMarks(request.getMarks());
		a.setMaxMarks(request.getMaxMarks());
		a.setPercentage(request.getPercentage());
		a.setRemarks(request.getRemarks());
		a.setStrengths(request.getStrengths());
		a.setImprovements(request.getImprovements());
		a.setRecommendations(request.getRecommendations());
		a.setUpdatedAt(LocalDateTime.now());

		assessmentRepo.save(a);
		return new ApiResponse(200, true, "Assessment Updated", a);
	}

	// Soft Delete
	public ApiResponse deleteAssessment(String id) {
		Optional<TraineeAssessment> existing = assessmentRepo.findByAssessmentIdAndDelFlag(id, "N");

		if (existing.isEmpty())
			return new ApiResponse(404, false, "Assessment Not Found", null);

		TraineeAssessment a = existing.get();
		a.markDeleted();
		assessmentRepo.save(a);

		return new ApiResponse(200, true, "Assessment Deleted", null);
	}
}
