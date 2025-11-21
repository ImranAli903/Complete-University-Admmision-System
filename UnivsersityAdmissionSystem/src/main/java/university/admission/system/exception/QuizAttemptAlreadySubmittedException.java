package university.admission.system.exception;

public class QuizAttemptAlreadySubmittedException extends RuntimeException {
    public QuizAttemptAlreadySubmittedException(String message) {
        super(message);
    }
}