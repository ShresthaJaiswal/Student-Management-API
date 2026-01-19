package com.example.demo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public Page<Department> getAllDepartment(Pageable pageable) {
        return departmentService.getAllDepartment(pageable);
    }

    @GetMapping("/department_id/{department_id}")
    public Department getDepartmentById(@PathVariable Long department_id) {
        return departmentService.getDepartmentById(department_id)
        .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    @PostMapping
    public Department createDepartment(Department department) {
        return departmentService.createDepartment(department);
    }

    @DeleteMapping("/department_id/{department_id}")
    public void deleteDepartmentById(@PathVariable Long department_id) {
        departmentService.deleteDepartmentById(department_id);
    }
}
