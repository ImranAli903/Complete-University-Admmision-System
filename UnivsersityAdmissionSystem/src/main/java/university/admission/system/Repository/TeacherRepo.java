package university.admission.system.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.Teacher;
@Repository
public interface TeacherRepo extends JpaRepository<Teacher,Long>{

	 Optional<Teacher> findByTeacherId(Long teacherId);

	
   
}
