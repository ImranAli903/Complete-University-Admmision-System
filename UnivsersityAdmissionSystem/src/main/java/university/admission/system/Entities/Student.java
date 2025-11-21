package university.admission.system.Entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Student {
	@Id
    private Long studentId;
    private String stdName;
    private String fName;
    private String surname;
    private String rollNo;
    private String remarks;
    
    @ManyToOne
    @JoinColumn(name = "batch_id")
    private Batch batch;
    
    @OneToMany(mappedBy = "student")
    private List<QuizAttempt> quizAttempts;
    @OneToMany
    private List<Course> course;
    
    

    public Student() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Student(Long studentId, String stdName, String fName, String surname, String rollNo, String remarks,
			Batch batch, List<QuizAttempt> quizAttempts, List<Course> course) {
		super();
		this.studentId = studentId;
		this.stdName = stdName;
		this.fName = fName;
		this.surname = surname;
		this.rollNo = rollNo;
		this.remarks = remarks;
		this.batch = batch;
		this.quizAttempts = quizAttempts;
		this.course = course;
	}
	// Getters and Setters
    

    public String getStdName() { return stdName; }
    public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public String getfName() {
		return fName;
	}
	public void setfName(String fName) {
		this.fName = fName;
	}
	public void setStdName(String stdName) { this.stdName = stdName; }

    public String getFName() { return fName; }
    public void setFName(String fName) { this.fName = fName; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Batch getBatch() { return batch; }
    public void setBatch(Batch batch) { this.batch = batch; }

    public List<QuizAttempt> getQuizAttempts() { return quizAttempts; }
    public void setQuizAttempts(List<QuizAttempt> quizAttempts) { this.quizAttempts = quizAttempts; }
}