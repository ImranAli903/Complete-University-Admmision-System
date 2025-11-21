package university.admission.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import university.admission.system.Entities.Program;

public interface ProgramRepo extends JpaRepository<Program,Integer>{
   public Program findById(int id);
   
   @Query("SELECT COUNT(p) FROM Program p WHERE p.department.deptId = :deptId")
   Integer countProgramsByDepartmentId(Integer deptId);
}
