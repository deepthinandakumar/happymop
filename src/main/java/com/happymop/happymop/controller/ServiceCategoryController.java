package com.happymop.happymop.controller;

import com.happymop.happymop.entity.ServiceCategory;
import com.happymop.happymop.servicel.ServiceCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class ServiceCategoryController {

    private final ServiceCategoryService service;

    @GetMapping
    public List<ServiceCategory> listAll() {
        return service.getAllCategories();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceCategory> getOne(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getCategoryById(id));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ServiceCategory> create(@RequestBody ServiceCategory category) {
        ServiceCategory saved = service.createCategory(category);
        return ResponseEntity.created(URI.create("/api/categories/" + saved.getCategoryId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ServiceCategory category) {
        try {
            ServiceCategory updated = service.updateCategory(id, category);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.deleteCategory(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }
}
