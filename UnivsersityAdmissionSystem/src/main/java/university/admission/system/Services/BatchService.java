package university.admission.system.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import university.admission.system.Entities.Batch;
import university.admission.system.Repository.BatchRepo;

@Service
public class BatchService {
	     @Autowired
        private BatchRepo  batchRepo;
	     
	     public List<Batch> getAllBatch(){
	    	 return   this.batchRepo.findAll();
	     }
	     
	     public Batch getByID(int id) {
	    	 return   this.batchRepo.findById(id);
	     }
	     
	     
	     
	     public Batch addBatch(Batch batch) {
	    	   return this.batchRepo.save(batch);
	     }
	     
	     public void updateBatch(int id,Batch batch) {
	    	 batch.setBatchId(id);
	    	 this.batchRepo.save(batch);
	     }
	     public void deleteBatch(int id) {
	    	   this.batchRepo.deleteById(id);
	     }
}
