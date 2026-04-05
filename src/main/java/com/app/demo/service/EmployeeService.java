package com.app.demo.service;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import com.app.demo.exception.ResourceNotFoundException;
import com.app.demo.model.Employee;
import com.app.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee save(Employee emp) {
        return repo.save(emp);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Page<Employee> getPaginated(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public List<Employee> sortByName() {
        return repo.findAll(Sort.by("name"));
    }

    public List<Employee> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    public Employee getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    public void delete(Long id) {
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        repo.delete(existing);
    }

    public Employee update(Long id, Employee emp) {
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        existing.setName(emp.getName());
        existing.setEmail(emp.getEmail());

        return repo.save(existing);
    }
}