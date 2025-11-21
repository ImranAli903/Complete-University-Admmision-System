package university.admission.system.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.Course;

@Repository
public interface CourseRepo extends JpaRepository<Course,Long>{
      Optional<Course> findByCourseName(String courseName);
}
