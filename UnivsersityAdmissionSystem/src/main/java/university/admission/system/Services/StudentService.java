package university.admission.system.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import university.admission.system.Entities.Lecture;
import university.admission.system.Entities.Student;
import university.admission.system.Repository.LectureRepo;
import university.admission.system.Repository.StudentRepo;

@Service
public class StudentService {
	       @Autowired
          private StudentRepo   studentRepo;
	       @Autowired
	       private LectureRepo lectureRepo;
	       
	       
	       public List<Student> searchStudents(String name, String rollNo, Integer batchId) {
	           return studentRepo.searchStudents(name, rollNo, batchId);
	       }
	       public List<Student> getAllStudent(){
	    	      return this.studentRepo.findAll();
	       }
	       
	       public Student getByID(Long id) {
	    	     return this.studentRepo.getById(id);
	       }
	       public Student addStudent(Student student) {
	    	  return    this.studentRepo.save(student);
	       }
	       
	       public Student updateStudent(Long id,Student student) {
	    	   student.setStudentId(id);
	    	   return this.studentRepo.save(student);
	       }
	       
	       public void deleteStudent(Long id) {
	    	   this.studentRepo.deleteById(id);
	       }
	       
	       public List<Lecture> getAllLetureByBatch(){
	    	  return this.lectureRepo.findAll();
	       }
	       
	       
}
