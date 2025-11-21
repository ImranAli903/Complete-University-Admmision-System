package university.admission.system.controllers;




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import university.admission.system.Entities.Quiz;
import university.admission.system.Services.QuizService;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5500"})
public class QuizController {
    
    @Autowired
    private QuizService quizService;
    
    @PostMapping("/generate/lecture/{lectureId}")
    public Quiz generateQuiz(@PathVariable Long lectureId) {
        return quizService.generateQuizFromLecture(lectureId);
    }
    
    @PostMapping
    public Quiz saveQuiz(@RequestBody Quiz quiz) {
        return quizService.saveQuiz(quiz);
    }
    
    @GetMapping("/lecture/{lectureId}")
    public List<Quiz> getLectureQuizzes(@PathVariable Long lectureId) {
        return quizService.getQuizzesByLecture(lectureId);
    }
    
    @GetMapping("/course/{courseId}")
    public List<Quiz> getCourseQuizzes(@PathVariable Long courseId) {
        return quizService.getQuizzesByCourse(courseId);
    }
    
    @GetMapping("/{quizId}")
    public Quiz getQuiz(@PathVariable Long quizId) {
        return quizService.getQuizById(quizId);
    }
}
