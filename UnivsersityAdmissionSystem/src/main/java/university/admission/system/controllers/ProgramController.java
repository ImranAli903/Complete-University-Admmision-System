package university.admission.system.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import university.admission.system.Entities.Program;
import university.admission.system.Services.ProgramService;

@RestController
@RequestMapping("/pro")
public class ProgramController {
	   @Autowired
    private ProgramService programService;
	   
	   @GetMapping
	   public List<Program> getAllPro(){
		   return  this.programService.getAll();
	   }
	   
	   @GetMapping("/{id}")
	   public Program getSingleProgram(@PathVariable int id) {
		   return  this.programService.getById(id);
	   }
	   
	   @PostMapping
	   public Program addProg(@RequestBody Program program) {
		  return  this.programService.addProgram(program);
	   }
	   
	   @DeleteMapping("/{id}")
	   public void deleteprogram(@PathVariable int id) {
		   this.programService.deleteProgram(id);
	   }
	   @PutMapping("/{id}")
	   public void UpdatePro(@PathVariable int id,@RequestBody Program program) {
		   this.programService.updateProgram(id, program);
	   }
}
