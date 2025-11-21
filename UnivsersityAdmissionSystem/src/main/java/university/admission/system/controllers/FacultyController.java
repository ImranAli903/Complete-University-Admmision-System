package university.admission.system.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import university.admission.system.Entities.Faculty;
import university.admission.system.Services.FacultyService;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
@RequestMapping("/faculties")  // API prefix
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @GetMapping
    public List<Faculty> getAllFaculties() {
        return facultyService.getAll();
    }
    @GetMapping("/{id}")
    public Faculty getFaculty(@PathVariable int id) {
    	 return facultyService.getSingleFac(id);
    }

    @PostMapping
    public Faculty addFaculty(@RequestBody Faculty faculty) {
        return facultyService.addFaculty(faculty);
    }

    @DeleteMapping("/{id}")
    public void deleteFaculty(@PathVariable int id) {
        facultyService.deleteFaculty(id);
    }

    @PutMapping("/{id}")
    public void updateFaculty(@PathVariable int id, @RequestBody Faculty faculty) {
         facultyService.updateFaculty(id, faculty);
    }
}
