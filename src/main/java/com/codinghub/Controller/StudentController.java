package com.codinghub.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.codinghub.Entity.Student;
import com.codinghub.Service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentService service;

    // ✅ ADD STUDENT
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody Student student) {
        try {
            Student saved = service.save(student);
            return ResponseEntity.status(201).body(saved);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());

            if (e.getMessage().contains("exists")) {
                return ResponseEntity.status(409).body(error);
            }

            return ResponseEntity.badRequest().body(error);
        }
    }

    // ✅ UPDATE STUDENT
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @Valid @RequestBody Student student) {
        try {
            Student updated = service.update(id, student);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());

            if (e.getMessage().contains("exists")) {
                return ResponseEntity.status(409).body(error);
            }

            return ResponseEntity.badRequest().body(error);
        }
    }

    // ✅ LIST
    @GetMapping
    public List<Student> getAll() {
        return service.findAll();
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
