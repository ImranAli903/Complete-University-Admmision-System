package university.admission.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import university.admission.system.Entities.Department;
import university.admission.system.Entities.Faculty;

public interface FacultyRepo extends JpaRepository<Faculty,Integer>{
	 public Faculty findById(int id);

}
