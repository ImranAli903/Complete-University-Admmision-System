package university.admission.system.exception;

public class QuizAlreadyAttemptedException extends RuntimeException {
    public QuizAlreadyAttemptedException(String message) {
        super(message);
    }
}