package university.admission.system.Services;

import java.util.List;
import java.util.Optional;

import university.admission.system.DTO.QuestionAnswerDTO;
import university.admission.system.Entities.QuizAttempt;

public interface QuizAttemptService {
    
    QuizAttempt startQuizAttempt(Integer studentId, Long quizId); // Changed to Integer
    
    QuizAttempt submitQuizAttempt(Long attemptId, List<QuestionAnswerDTO> answers);
    
    Optional<QuizAttempt> getQuizAttemptById(Long attemptId);
    
    List<QuizAttempt> getQuizAttemptsByStudent(Integer studentId); // Changed to Integer
    
    List<QuizAttempt> getQuizAttemptsByQuiz(Long quizId);
    
    Optional<QuizAttempt> getLatestAttemptByStudentAndQuiz(Integer studentId, Long quizId); // Changed to Integer
    
    boolean hasStudentAttemptedQuiz(Integer studentId, Long quizId); // Changed to Integer
    
    Double calculateAndSaveScore(Long attemptId);
    
    void deleteQuizAttempt(Long attemptId);
    
    QuizAttempt updateQuizAttempt(QuizAttempt quizAttempt);
}