package university.admission.system.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import university.admission.system.Entities.Program;
import university.admission.system.Repository.ProgramRepo;

@Service
public class ProgramService {
	    @Autowired
       private ProgramRepo  programRepo;
	    
	    public List<Program> getAll(){
	    	return this.programRepo.findAll();
	    }
	    
	    public Program getById(int id) {
	    	return this.programRepo.findById(id);
	    }
	    public Program addProgram(Program program) {
	    	 return  this.programRepo.save(program);
	    }
	    
	    public void updateProgram(int id,Program program) {
	    	  program.setProId(id);
	    	  this.programRepo.save(program);
	    }
	    
	    public void deleteProgram(int id) {
	    	this.programRepo.deleteById(id);
	    }
}
