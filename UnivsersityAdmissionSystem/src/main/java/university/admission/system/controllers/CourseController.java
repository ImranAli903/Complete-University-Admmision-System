package university.admission.system.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import university.admission.system.Entities.Course;
import university.admission.system.Services.CourseService;

@RestController
@RequestMapping("/api/course")
public class CourseController {
	
	        @Autowired
	       private CourseService courseService;
	        
	        @GetMapping()
	        public ResponseEntity<List<Course>>  allCourses(){
	        	  List<Course> courses=this.courseService.getAllCourses();
	        	 return ResponseEntity.ok(courses);
	        	
	        }
	        

}
