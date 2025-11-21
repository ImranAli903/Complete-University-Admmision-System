package university.admission.system.DTO;



import java.util.List;

public class TeacherDTO {
    private String teacherName;
    private String email;
    private String phone;
    private String qualification;
    private String specialization;
    private Long departmentId;
    private List<Long> courseIds;

    // Constructors
    public TeacherDTO() {}

    public TeacherDTO(String teacherName, String email, String phone, String qualification, String specialization, Long departmentId, List<Long> courseIds) {
        this.teacherName = teacherName;
        this.email = email;
        this.phone = phone;
        this.qualification = qualification;
        this.specialization = specialization;
        this.departmentId = departmentId;
        this.courseIds = courseIds;
    }

    // Getters and Setters
    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public List<Long> getCourseIds() { return courseIds; }
    public void setCourseIds(List<Long> courseIds) { this.courseIds = courseIds; }
}
