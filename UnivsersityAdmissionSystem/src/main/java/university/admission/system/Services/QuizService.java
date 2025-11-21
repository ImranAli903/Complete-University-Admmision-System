package university.admission.system.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import university.admission.system.Entities.Batch;
import university.admission.system.Entities.Lecture;
import university.admission.system.Entities.Quiz;
import university.admission.system.Repository.QuizRepo;
import university.admission.system.exception.LectureNotFoundException;

@Service
public class QuizService {
    
    @Autowired
    private QuizRepo quizRepository;
    
    @Autowired
    private AIService aiService;
    
    @Autowired
    private LectureService lectureService;
    
    public Quiz generateQuizFromLecture(Long lectureId) {
        try {
            Lecture lecture = lectureService.getLectureById(lectureId);
            return aiService.generateQuizFromLecture(lecture);
        } catch (LectureNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error generating quiz for lecture id " + lectureId + ": " + e.getMessage(), e);
        }
    }
    
    public Quiz saveQuiz(Quiz quiz) {
    	 
        return quizRepository.save(quiz);
    }
    
    public List<Quiz> getQuizzesByLecture(Long lectureId ) {
        return quizRepository.findByLectureLectureId(lectureId);
    }
    
    public List<Quiz> getQuizzesByCourse(Long courseId) {
        return quizRepository.findByLectureCourseCourseId(courseId);
    }
    
    public Quiz getQuizById(Long quizId) {
        return quizRepository.findById(quizId).orElse(null);
    }
}