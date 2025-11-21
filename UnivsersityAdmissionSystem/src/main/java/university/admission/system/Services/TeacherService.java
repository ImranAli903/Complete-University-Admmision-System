package university.admission.system.Services;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import university.admission.system.DTO.TeacherDTO;
import university.admission.system.Entities.Course;
import university.admission.system.Entities.Department;
import university.admission.system.Entities.Teacher;
import university.admission.system.Repository.CourseRepo;
import university.admission.system.Repository.DepartmentRepo;
import university.admission.system.Repository.TeacherRepo;
import university.admission.system.exception.ResourceNotFoundException;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepo teacherRepo;

    @Autowired
    private DepartmentRepo departmentRepo;

    @Autowired
    private CourseRepo courseRepo;

    // Create or Update Teacher
    public Teacher createTeacher(TeacherDTO dto) {
        Teacher teacher = new Teacher();
        mapDtoToEntity(dto, teacher);
        return teacherRepo.save(teacher);
    }

    public Teacher updateTeacher(Long id, TeacherDTO dto) {
        Teacher teacher = teacherRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + id));
        mapDtoToEntity(dto, teacher);
        return teacherRepo.save(teacher);
    }

    public Teacher getTeacherById(Long id) {
        return teacherRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + id));
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepo.findAll();
    }

    public void deleteTeacher(Long id) {
        Teacher teacher = teacherRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + id));
        teacherRepo.delete(teacher);
    }

    // Map DTO to Entity
    private void mapDtoToEntity(TeacherDTO dto, Teacher teacher) {
        teacher.setTeacherName(dto.getTeacherName());
        teacher.setEmail(dto.getEmail());
        teacher.setPhone(dto.getPhone());
        teacher.setQualification(dto.getQualification());
        teacher.setSpecialization(dto.getSpecialization());

        // FIXED: use Optional correctly
        Department dept = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id " + dto.getDepartmentId()));
        teacher.setDepartment(dept);

        List<Course> courses = dto.getCourseIds().stream()
                .map(courseId -> courseRepo.findById(courseId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Course not found with id " + courseId)))
                .collect(Collectors.toList());

        teacher.setCourses(courses);
    }

}

