package university.admission.system.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import university.admission.system.Entities.Course;
import university.admission.system.Repository.CourseRepo;

@Service
public class CourseService {
	       @Autowired				
           private CourseRepo  courseRepo;
	       
	       
	       public List<Course> getAllCourses(){
	    	   List<Course> courses =  this.courseRepo.findAll();
	    	   if(courses.isEmpty()) {
	    		   throw new RuntimeException("course not found");
	    	   }
	    	   return courses;
	    	    
	       }
	       
	       public Optional<Course> getCourseByIdAndName(Long courseId, String courseName) {
	    	    if (courseId != null) {
	    	        return courseRepo.findById(courseId);
	    	    } else if (courseName != null && !courseName.isEmpty()) {
	    	        return courseRepo.findByCourseName(courseName); // make sure it returns Optional<Course>
	    	    } else {
	    	        throw new IllegalArgumentException("Either courseId or courseName must be provided");
	    	    }
	    	}

	       
	       public void DeleteCourseById(Long courseId) {
	    	  this.courseRepo.deleteById(courseId);
	    	  
	       }
	       
	       public void UpdateCourse(Long id ,Course course) {
	    	      course.setCourseId(id);
	    	      this.courseRepo.save(course);
	       }
	       
	       
}
