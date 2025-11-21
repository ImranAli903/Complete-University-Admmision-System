package university.admission.system.Entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Program {
    @Id
    private int proId;
    private String proName;
    private String durationInSemester;
    private String remarks;
    
    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;
    
    @OneToMany(mappedBy = "program")
    private List<Batch> batches;
    
    @OneToMany(mappedBy = "program")
    private List<Course> courses;

    // Getters and Setters
    public int getProId() { return proId; }
    public void setProId(int proId) { this.proId = proId; }

    public String getProName() { return proName; }
    public void setProName(String proName) { this.proName = proName; }

    public String getDurationInSemester() { return durationInSemester; }
    public void setDurationInSemester(String durationInSemester) { this.durationInSemester = durationInSemester; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public List<Batch> getBatches() { return batches; }
    public void setBatches(List<Batch> batches) { this.batches = batches; }

    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}