package university.admission.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import university.admission.system.Entities.Batch;

public interface BatchRepo extends JpaRepository<Batch,Integer>{
	public Batch findById(int id);
}
