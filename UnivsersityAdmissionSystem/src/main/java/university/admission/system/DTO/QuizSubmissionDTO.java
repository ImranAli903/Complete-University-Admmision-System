package university.admission.system.DTO;

import java.util.List;

public class QuizSubmissionDTO {
    private Long attemptId;
    private List<QuestionAnswerDTO> answers;
	public QuizSubmissionDTO(Long attemptId, List<QuestionAnswerDTO> answers) {
		super();
		this.attemptId = attemptId;
		this.answers = answers;
	}
	public Long getAttemptId() {
		return attemptId;
	}
	public void setAttemptId(Long attemptId) {
		this.attemptId = attemptId;
	}
	public List<QuestionAnswerDTO> getAnswers() {
		return answers;
	}
	public void setAnswers(List<QuestionAnswerDTO> answers) {
		this.answers = answers;
	}

    
    
    
}