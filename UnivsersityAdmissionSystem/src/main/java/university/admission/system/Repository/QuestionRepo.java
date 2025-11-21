package university.admission.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question,Long>{

}
