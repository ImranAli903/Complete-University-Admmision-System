package university.admission.system.Services.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import university.admission.system.DTO.QuestionAnswerDTO;
import university.admission.system.Entities.QuizAttempt;
import university.admission.system.Repository.OptionRepo;
import university.admission.system.Repository.QuestionRepo;
import university.admission.system.Repository.QuizAttemptRepo;
import university.admission.system.Repository.QuizRepo;
import university.admission.system.Repository.StudentAnswerRepo;
import university.admission.system.Repository.StudentRepo;
import university.admission.system.Services.QuizAttemptService;

@Service
//@Transactional
public class QuizAttemptServiceImpl implements QuizAttemptService {

    private final QuizAttemptRepo quizAttemptRepository;
    private final StudentRepo studentRepository;
    private final QuizRepo quizRepository;
    private final StudentAnswerRepo studentAnswerRepository;
    private final QuestionRepo questionRepository;
    private final OptionRepo optionRepository;

      
        

	public QuizAttemptServiceImpl(QuizAttemptRepo quizAttemptRepository, StudentRepo studentRepository,
			QuizRepo quizRepository, StudentAnswerRepo studentAnswerRepository, QuestionRepo questionRepository,
			OptionRepo optionRepository) {
		super();
		this.quizAttemptRepository = quizAttemptRepository;
		this.studentRepository = studentRepository;
		this.quizRepository = quizRepository;
		this.studentAnswerRepository = studentAnswerRepository;
		this.questionRepository = questionRepository;
		this.optionRepository = optionRepository;
	}

	@Override
	public QuizAttempt startQuizAttempt(Integer studentId, Long quizId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public QuizAttempt submitQuizAttempt(Long attemptId, List<QuestionAnswerDTO> answers) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<QuizAttempt> getQuizAttemptById(Long attemptId) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<QuizAttempt> getQuizAttemptsByStudent(Integer studentId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<QuizAttempt> getQuizAttemptsByQuiz(Long quizId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<QuizAttempt> getLatestAttemptByStudentAndQuiz(Integer studentId, Long quizId) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public boolean hasStudentAttemptedQuiz(Integer studentId, Long quizId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Double calculateAndSaveScore(Long attemptId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteQuizAttempt(Long attemptId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public QuizAttempt updateQuizAttempt(QuizAttempt quizAttempt) {
		// TODO Auto-generated method stub
		return null;
	}
	
}