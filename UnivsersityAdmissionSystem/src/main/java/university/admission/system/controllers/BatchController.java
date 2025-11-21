package university.admission.system.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import university.admission.system.Entities.Batch;
import university.admission.system.Services.BatchService;

@RestController
@RequestMapping("/batch")
public class BatchController {
	   @Autowired
      private BatchService batchService;
	   
	   
	   @GetMapping
	   public List<Batch> getAllBatchies(){
		  return  this.batchService.getAllBatch();
	   }
	   
	   @GetMapping("/{id}")
	   public Batch getSingleBatch(@PathVariable int id) {
		  return  this.batchService.getByID(id);
	   }
	   
	   @PostMapping
	   public Batch addbatch(@RequestBody Batch batch) {
		   return this.batchService.addBatch(batch);
	   }
	   
	   @PutMapping("/{id}")
	   public void UpdateBatch(@PathVariable int id,@RequestBody Batch batch) {
		   this.batchService.updateBatch(id, batch);
	   }
	   
	   @DeleteMapping("/{id}")
	   public void DeleteBatch(@PathVariable int id) {
		   this.batchService.deleteBatch(id);
	   }
}
