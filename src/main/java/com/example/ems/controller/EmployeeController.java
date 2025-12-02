package com.example.ems.controller;

import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepository repo;

    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody Employee e) {
        if (e.getDateOfJoining() == null) e.setDateOfJoining(LocalDate.now());
        Employee saved = repo.save(e);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Integer id) {
        return repo.findById(id).map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Integer id, @RequestBody Employee dto) {
        return repo.findById(id).map(e -> {
            if (dto.getFirstName() != null) e.setFirstName(dto.getFirstName());
            if (dto.getLastName() != null) e.setLastName(dto.getLastName());
            if (dto.getEmail() != null) e.setEmail(dto.getEmail());
            e.setDepartment(dto.getDepartment());
            e.setJobTitle(dto.getJobTitle());
            e.setSalary(dto.getSalary());
            e.setDateOfJoining(dto.getDateOfJoining());
            Employee updated = repo.save(e);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> delete(@PathVariable Integer id) {
        repo.findById(id).ifPresent(repo::delete);
        return ResponseEntity.ok(Map.of("message","Deleted"));
    }

    @GetMapping
    public ResponseEntity<Page<Employee>> search(
        @RequestParam(value="q", defaultValue="") String q,
        @RequestParam(value="page", defaultValue="0") int page,
        @RequestParam(value="size", defaultValue="10") int size,
        @RequestParam(value="sort", defaultValue="id,asc") String sort) {

        String[] parts = sort.split(",");
        Sort s = Sort.by(Sort.Direction.fromString(parts[1]), parts[0]);
        Pageable pageable = PageRequest.of(page, size, s);
        Page<Employee> p = repo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(q,q,q,pageable);
        return ResponseEntity.ok(p);
    }
}
