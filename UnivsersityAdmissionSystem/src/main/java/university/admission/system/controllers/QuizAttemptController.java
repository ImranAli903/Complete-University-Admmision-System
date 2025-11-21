package university.admission.system.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import university.admission.system.DTO.QuestionAnswerDTO;
import university.admission.system.Entities.QuizAttempt;
import university.admission.system.Services.QuizAttemptService;
import university.admission.system.exception.OptionNotFoundException;
import university.admission.system.exception.QuestionNotFoundException;
import university.admission.system.exception.QuizAlreadyAttemptedException;
import university.admission.system.exception.QuizAttemptAlreadySubmittedException;
import university.admission.system.exception.QuizAttemptNotFoundException;
import university.admission.system.exception.QuizNotActiveException;
import university.admission.system.exception.QuizNotFoundException;
import university.admission.system.exception.StudentNotFoundException;

@RestController
@RequestMapping("/api/quiz-attempts")
public class QuizAttemptController {

    private final QuizAttemptService quizAttemptService;

    public QuizAttemptController(QuizAttemptService quizAttemptService) {
        this.quizAttemptService = quizAttemptService;
    }

    @PostMapping("/start")
    public ResponseEntity<?> startQuizAttempt(
            @RequestParam Integer studentId, // Changed to Integer
            @RequestParam Long quizId) {
        try {
            QuizAttempt attempt = quizAttemptService.startQuizAttempt(studentId, quizId);
            return ResponseEntity.ok(attempt);
        } catch (StudentNotFoundException | QuizNotFoundException | 
                 QuizNotActiveException | QuizAlreadyAttemptedException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/{attemptId}/submit")
    public ResponseEntity<?> submitQuizAttempt(
            @PathVariable Long attemptId,
            @RequestBody List<QuestionAnswerDTO> answers) {
        try {
            QuizAttempt attempt = quizAttemptService.submitQuizAttempt(attemptId, answers);
            return ResponseEntity.ok(attempt);
        } catch (QuizAttemptNotFoundException | QuizAttemptAlreadySubmittedException |
                 QuestionNotFoundException | OptionNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/{attemptId}")
    public ResponseEntity<?> getQuizAttemptById(@PathVariable Long attemptId) {
        try {
            return quizAttemptService.getQuizAttemptById(attemptId)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error retrieving quiz attempt");
        }
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getQuizAttemptsByStudent(@PathVariable Integer studentId) { // Changed to Integer
        try {
            List<QuizAttempt> attempts = quizAttemptService.getQuizAttemptsByStudent(studentId);
            return ResponseEntity.ok(attempts);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<?> getQuizAttemptsByQuiz(@PathVariable Long quizId) {
        try {
            List<QuizAttempt> attempts = quizAttemptService.getQuizAttemptsByQuiz(quizId);
            return ResponseEntity.ok(attempts);
        } catch (QuizNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{attemptId}")
    public ResponseEntity<?> deleteQuizAttempt(@PathVariable Long attemptId) {
        try {
            quizAttemptService.deleteQuizAttempt(attemptId);
            return ResponseEntity.noContent().build();
        } catch (QuizAttemptNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // Global exception handler for this controller
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("An unexpected error occurred: " + e.getMessage());
    }
}