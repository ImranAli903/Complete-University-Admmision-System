package university.admission.system.Entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Faculty {
    @Id
    @Column(name = "fac_id")
    private int facId;
    private String facName;
    private String remarks;
    
    @OneToMany(mappedBy = "faculty")
    private List<Department> departments;

    public Faculty() {}

    public Faculty(int facId, String facName, String remarks) {
        this.facId = facId;
        this.facName = facName;
        this.remarks = remarks;
    }

    // Getters and Setters
    public int getFacId() { return facId; }
    public void setFacId(int facId) { this.facId = facId; }

    public String getFacName() { return facName; }
    public void setFacName(String facName) { this.facName = facName; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }
}