package university.admission.system.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import university.admission.system.Entities.Student;

public interface StudentRepo extends JpaRepository<Student, Long> { // Changed Integer to Long
    
    // ✅ Find student by ID (use the built-in findById instead)
    // Remove this: public Student findById(Long studentId);
    
    Integer countByBatchBatchId(Integer batchId);
    
    List<Student> findByBatchBatchId(Integer batchId);
    
    @Query("SELECT s FROM Student s WHERE " +
           "(:name IS NULL OR LOWER(s.stdName) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:rollNo IS NULL OR s.rollNo = :rollNo) AND " +
           "(:batchId IS NULL OR s.batch.batchId = :batchId)")
    List<Student> searchStudents(@Param("name") String name, 
                                @Param("rollNo") String rollNo, 
                                @Param("batchId") Integer batchId);
}