package university.admission.system.Services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import university.admission.system.Entities.Batch;
import university.admission.system.Entities.ContentType;
import university.admission.system.Entities.Course;
import university.admission.system.Entities.Lecture;
import university.admission.system.Entities.Teacher;
import university.admission.system.Repository.LectureRepo;
import university.admission.system.exception.LectureNotFoundException;

@Service
public class LectureService {
    
    @Autowired
    private LectureRepo lectureRepository;
    
    @Autowired
    private AIService aiService;
    
    @Value("${lecture.upload-dir:./uploads}")
    private String uploadDir;
    
    public Lecture getLectureById(Long lectureId) {
    	  
        return lectureRepository.findById(lectureId)
                .orElseThrow(() -> new LectureNotFoundException("Lecture not found with id: " + lectureId));
    }
    
    public Lecture uploadLecture(MultipartFile file, String title, String description, 
                               ContentType type, Course course, Teacher teacher) throws IOException {
        
        // Create upload directory if not exists
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        
        
        // Save file
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);
        
        // Create lecture entity
        Lecture lecture = new Lecture();
        lecture.setTitle(title);
        lecture.setDescription(description);
        lecture.setType(type);
        lecture.setFilePath(filePath.toString());
        lecture.setCourse(course);
        lecture.setTeacher(teacher);
        lecture.setLectureDate(LocalDate.now());
        
        // Generate transcript using AI service
        try {
            String fileContent = "Content from file: " + file.getOriginalFilename();
            String transcript = aiService.generateTranscript(fileContent, type);
            lecture.setTranscript(transcript);
        } catch (Exception e) {
            // Fallback transcript if AI service fails
            lecture.setTranscript("Transcript generation failed. Original content: " + title + " - " + description);
        }
        
        return lectureRepository.save(lecture);
    }
    
    public List<Lecture> getLecturesByCourse(Long courseId) {
        return lectureRepository.findByCourseCourseIdOrderByLectureDateDesc(courseId);
    }
    
    public List<Lecture> getLecturesByTeacher(Long teacherId) {
        return lectureRepository.findByTeacherTeacherIdOrderByLectureDateDesc(teacherId);
    }
}