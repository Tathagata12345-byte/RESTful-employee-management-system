package com.app.demo.controller;

import jakarta.validation.Valid;
import com.app.demo.model.Employee;
import com.app.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee addEmployee(@Valid @RequestBody Employee emp) {
        return service.save(emp);
    }

    @GetMapping("/sort")
    public List<Employee> sort() {
        return service.sortByName();
    }

    @GetMapping("/page")
    public List<Employee> getPaginated(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getPaginated(page, size).getContent();
    }

    @GetMapping("/search")
    public List<Employee> search(@RequestParam String name) {
        return service.searchByName(name);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee emp) {
        return service.update(id, emp);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted";
    }
}