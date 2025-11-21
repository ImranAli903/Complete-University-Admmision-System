package university.admission.system.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import university.admission.system.Entities.Department;
import university.admission.system.Services.DepartmentService;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
@RequestMapping("/dept")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public List<Department> getAllDept() {
        return this.departmentService.getAllDept();
    }

    @GetMapping("/{id}")
    public Department getSingleDept(@PathVariable Long id) {
        return this.departmentService.getById(id);
    }

    @PostMapping
    public Department addDept(@RequestBody Department department) {
        if (department != null) {
            return this.departmentService.addDepartment(department);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department cannot be null");
        }
    }

    @DeleteMapping("/{id}")
    public void deleteDept(@PathVariable Long id) {
        this.departmentService.deleteDepartment(id);
    }

    @PutMapping("/{id}")
    public void updateDept(@PathVariable Long id, @RequestBody Department department) {
        this.departmentService.updateDepartment(id, department);
    }
}
