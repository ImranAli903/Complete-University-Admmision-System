package university.admission.system.DTO;

public class QuestionAnswerDTO {
    private Long questionId;
    private Long selectedOptionId;

    // Constructors
    public QuestionAnswerDTO() {}
    
    public QuestionAnswerDTO(Long questionId, Long selectedOptionId) {
        this.questionId = questionId;
        this.selectedOptionId = selectedOptionId;
    }

    // Getters and Setters
    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    
    public Long getSelectedOptionId() { return selectedOptionId; }
    public void setSelectedOptionId(Long selectedOptionId) { this.selectedOptionId = selectedOptionId; }
}