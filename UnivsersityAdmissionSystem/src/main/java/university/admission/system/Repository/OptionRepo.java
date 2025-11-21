package university.admission.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import university.admission.system.Entities.Option;
@Repository
public interface OptionRepo extends JpaRepository<Option,Integer>{

}
