package university.admission.system.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.Lecture;

@Repository
public interface LectureRepo extends JpaRepository<Lecture,Long>{
	 List<Lecture> findByCourseCourseIdOrderByLectureDateDesc(Long courseId);
	    List<Lecture> findByTeacherTeacherIdOrderByLectureDateDesc(Long teacherId);

}
