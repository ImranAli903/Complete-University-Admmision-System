package university.admission.system.exception;

public class QuizNotActiveException extends RuntimeException {
    public QuizNotActiveException(String message) {
        super(message);
    }
}
