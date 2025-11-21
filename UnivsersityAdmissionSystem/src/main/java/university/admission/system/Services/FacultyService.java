package university.admission.system.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import university.admission.system.Entities.Faculty;
import university.admission.system.Repository.FacultyRepo;

@Service
@Transactional
public class FacultyService {
    @Autowired
    private FacultyRepo facultyRepo;

    public List<Faculty> getAll() {
        return facultyRepo.findAll();
    }

    public Faculty addFaculty(Faculty faculty) {
        return facultyRepo.save(faculty);
    }
    
    public Faculty getSingleFac(int id) {
    	return facultyRepo.findById(id);
    }

    public void deleteFaculty(int id) {
        facultyRepo.deleteById(id);
    }

    public void updateFaculty(int id, Faculty faculty) {
           faculty.setFacId(id);
           this.facultyRepo.save(faculty);
       
    }
}