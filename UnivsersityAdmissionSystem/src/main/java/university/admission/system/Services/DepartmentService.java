package university.admission.system.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import university.admission.system.Entities.Department;
import university.admission.system.Repository.DepartmentRepo;

@Service
public class DepartmentService {
	      @Autowired
         private DepartmentRepo  departmentRepo;
	      
	      public List<Department> getAllDept(){
	    	  return this.departmentRepo.findAll();
	      }
	      
//	      public Department getById(Long id) {
//	    	return   this.departmentRepo.findById(id);
//	      }
//	      
	      public Department addDepartment(Department department) {
	    	return   this.departmentRepo.save(department);
	      }
	      
	      public void updateDepartment(Long id,Department department) {
	    	    department.setDeptId(id);
	    	    this.departmentRepo.save(department);
	      }
	      
	      public void deleteDepartment(Long id) {
	    	  this.departmentRepo.deleteById(id);
	      }

		public Department getById(Long id) {
			return this.getById(id);
			
		}
}
