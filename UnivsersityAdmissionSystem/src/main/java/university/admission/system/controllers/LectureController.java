package university.admission.system.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import university.admission.system.Entities.ContentType;
import university.admission.system.Entities.Lecture;
import university.admission.system.Services.LectureService;

@RestController
@RequestMapping("/api/lectures")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5500","*"})
public class LectureController {
    
    @Autowired
    private LectureService lectureService;
    
    @PostMapping("/upload")
    public ResponseEntity<?> uploadLecture(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("type") ContentType type,
            @RequestParam("courseId") Long courseId,
            @RequestParam("teacherId") Long teacherId) {
        
        try {
            // In production, you would fetch course and teacher by ID
            Lecture lecture = lectureService.uploadLecture(file, title, description, type, null, null);
            return ResponseEntity.ok(lecture);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("File upload failed: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/course/{courseId}")
    public List<Lecture> getCourseLectures(@PathVariable Long courseId) {
        return lectureService.getLecturesByCourse(courseId);
    }
    
    @GetMapping("/teacher/{teacherId}")
    public List<Lecture> getTeacherLectures(@PathVariable Long teacherId) {
        return lectureService.getLecturesByTeacher(teacherId);
    }
    
    @GetMapping("/{lectureId}")
    public ResponseEntity<Lecture> getLecture(@PathVariable Long lectureId) {
        try {
            Lecture lecture = lectureService.getLectureById(lectureId);
            return ResponseEntity.ok(lecture);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}