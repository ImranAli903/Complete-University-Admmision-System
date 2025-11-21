package university.admission.system.Entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Batch {
    @Id
    private int batchId;
    private String batchYear;
    private String shift;
    private String batchGroup;
    private String remarks;
    
    @ManyToOne
    @JoinColumn(name = "pro_id")
    private Program program;
    
    @OneToMany(mappedBy = "batch")
    private List<Student> students;
    @OneToMany
    private List<Lecture> lecture;
    
    
   

    public List<Lecture> getLecture() {
		return lecture;
	}
	public void setLecture(List<Lecture> lecture) {
		this.lecture = lecture;
	}
	// Getters and Setters
    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }

    public String getBatchYear() { return batchYear; }
    public void setBatchYear(String batchYear) { this.batchYear = batchYear; }

    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }

    public String getBatchGroup() { return batchGroup; }
    public void setBatchGroup(String batchGroup) { this.batchGroup = batchGroup; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}