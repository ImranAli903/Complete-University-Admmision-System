package university.admission.system.Entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;
    private String courseCode;
    private String courseName;
    private String description;
    private Integer creditHours;
    
    @ManyToOne
    @JoinColumn(name = "pro_id")
    private Program program;
    
    @ManyToMany(mappedBy = "courses")
    private List<Teacher> teachers;
    
    @OneToMany(mappedBy = "course")
    private List<Lecture> lectures;
    @ManyToOne
    private Student student;

    // Constructors, Getters and Setters
    public Course() {}

   

    public Course(Long courseId, String courseCode, String courseName, String description, Integer creditHours,
			Program program, List<Teacher> teachers, List<Lecture> lectures, Student student) {
		super();
		this.courseId = courseId;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.description = description;
		this.creditHours = creditHours;
		this.program = program;
		this.teachers = teachers;
		this.lectures = lectures;
		this.student = student;
	}



	// Getters and Setters
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getCreditHours() { return creditHours; }
    public void setCreditHours(Integer creditHours) { this.creditHours = creditHours; }

    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }

    public List<Teacher> getTeachers() { return teachers; }
    public void setTeachers(List<Teacher> teachers) { this.teachers = teachers; }

    public List<Lecture> getLectures() { return lectures; }
    public void setLectures(List<Lecture> lectures) { this.lectures = lectures; }
}
