package university.admission.system.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.QuizAttempt;

@Repository
public interface QuizAttemptRepo extends JpaRepository<QuizAttempt, Long> {

    // ✅ Find all quiz attempts by a specific student
    List<QuizAttempt> findByStudentStudentId(Long studentId);

    // ✅ Find all quiz attempts for a specific quiz - FIXED
    List<QuizAttempt> findByQuizId(Long quizId);

    // ✅ Find a single quiz attempt by both student ID and quiz ID - FIXED
    Optional<QuizAttempt> findByStudentStudentIdAndQuizId(Long studentId, Long quizId);

    // ✅ Check if a student has already attempted a quiz - ADD THIS METHOD
    boolean existsByStudentStudentIdAndQuizId(Long studentId, Long quizId);

    // ✅ Count total attempts made for a specific quiz - FIXED
    @Query("SELECT COUNT(qa) FROM QuizAttempt qa WHERE qa.quiz.id = :quizId")
    Long countAttemptsByQuizId(@Param("quizId") Long quizId);

    // ✅ Get a specific attempt record for a student and quiz combination - FIXED
    @Query("SELECT qa FROM QuizAttempt qa WHERE qa.student.studentId = :studentId AND qa.quiz.id = :quizId")
    Optional<QuizAttempt> findAttemptByStudentAndQuiz(@Param("studentId") Long studentId,
                                                      @Param("quizId") Long quizId);
}