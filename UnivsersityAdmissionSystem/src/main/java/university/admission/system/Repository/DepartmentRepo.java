package university.admission.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.Department;
@Repository
public interface DepartmentRepo extends JpaRepository<Department,Long>{
     
}
