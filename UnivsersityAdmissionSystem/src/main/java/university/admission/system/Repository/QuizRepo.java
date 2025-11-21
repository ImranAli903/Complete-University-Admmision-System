package university.admission.system.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import university.admission.system.Entities.Quiz;

public interface QuizRepo extends JpaRepository<Quiz,Long>{
	List<Quiz> findByLectureLectureId(Long lectureId);
    List<Quiz> findByLectureCourseCourseId(Long courseId);

}
