package university.admission.system.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class StudentAnswer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long answerId;
    
    @ManyToOne
    @JoinColumn(name = "attempt_id")
    private QuizAttempt attempt;
    
    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;
    
    @ManyToOne
    @JoinColumn(name = "selected_option_id")
    private Option selectedOption;
    
    private Boolean isCorrect;
    
    // Constructors
    public StudentAnswer() {}
    
    public StudentAnswer(QuizAttempt attempt, Question question, Option selectedOption) {
        this.attempt = attempt;
        this.question = question;
        this.selectedOption = selectedOption;
        // Auto-set correctness based on the selected option
        this.isCorrect = selectedOption != null && selectedOption.getIsCorrect();
    }
    
    // Getters and Setters
    public Long getAnswerId() { return answerId; }
    public void setAnswerId(Long answerId) { this.answerId = answerId; }
    
    public QuizAttempt getAttempt() { return attempt; }
    public void setAttempt(QuizAttempt attempt) { this.attempt = attempt; }
    
    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }
    
    public Option getSelectedOption() { return selectedOption; }
    public void setSelectedOption(Option selectedOption) { 
        this.selectedOption = selectedOption;
        // Update correctness when option changes
        if (selectedOption != null) {
            this.isCorrect = selectedOption.getIsCorrect();
        }
    }
    
    public Boolean getIsCorrect() { return isCorrect; }
    public void setIsCorrect(Boolean isCorrect) { this.isCorrect = isCorrect; }
    
    // Helper method for stream operations
    public boolean isCorrect() {
        return Boolean.TRUE.equals(isCorrect);
    }
}