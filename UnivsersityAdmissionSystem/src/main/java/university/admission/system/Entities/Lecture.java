package university.admission.system.Entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Lecture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long lectureId;
    private String title;
    private String description;
    
    @Enumerated(EnumType.STRING)
    private ContentType type;
    
    private String filePath;
    private String transcript;
    private LocalDate lectureDate;
    
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
    
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;
    
    @OneToMany(mappedBy = "lecture")
    private List<Quiz> quizzes;
    @ManyToOne
    private Batch batch;
    
    

    // Constructors, Getters and Setters
    public Lecture() {}

  

    // ... existing getters and setters ...
    
    

    public Lecture(Long lectureId, String title, String description, ContentType type, String filePath,
			String transcript, LocalDate lectureDate, Course course, Teacher teacher, List<Quiz> quizzes, Batch batch) {
		super();
		this.lectureId = lectureId;
		this.title = title;
		this.description = description;
		this.type = type;
		this.filePath = filePath;
		this.transcript = transcript;
		this.lectureDate = lectureDate;
		this.course = course;
		this.teacher = teacher;
		this.quizzes = quizzes;
		this.batch = batch;
	}



	public Batch getBatch() {
		return batch;
	}



	public void setBatch(Batch batch) {
		this.batch = batch;
	}



	public ContentType getType() { return type; }
    public Long getLectureId() {
		return lectureId;
	}

	public void setLectureId(Long lectureId) {
		this.lectureId = lectureId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}

	public List<Quiz> getQuizzes() {
		return quizzes;
	}

	public void setQuizzes(List<Quiz> quizzes) {
		this.quizzes = quizzes;
	}

	public void setType(ContentType type) { this.type = type; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getTranscript() { return transcript; }
    public void setTranscript(String transcript) { this.transcript = transcript; }

    public LocalDate getLectureDate() { return lectureDate; }
    public void setLectureDate(LocalDate lectureDate) { this.lectureDate = lectureDate; }
}