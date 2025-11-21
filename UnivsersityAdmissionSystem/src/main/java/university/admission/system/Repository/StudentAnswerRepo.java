package university.admission.system.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.StudentAnswer;

@Repository
public interface StudentAnswerRepo extends JpaRepository<StudentAnswer, Long> {

    // ✅ FIXED: Using derived query method with correct field names
    List<StudentAnswer> findByAttempt_Student_StudentIdAndAttempt_Quiz_Id(Long studentId, Long quizId);
    
    // ✅ This one is correct - QuizAttempt has 'attemptId'
    List<StudentAnswer> findByAttempt_AttemptId(Long attemptId);
    
    @Modifying
    @Query("DELETE FROM StudentAnswer sa WHERE sa.attempt.attemptId = :attemptId")
    void deleteByAttemptAttemptId(@Param("attemptId") Long attemptId);
}