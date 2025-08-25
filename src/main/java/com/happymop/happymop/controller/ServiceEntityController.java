package com.happymop.happymop.controller;

import com.happymop.happymop.entity.ServiceEntity;
import com.happymop.happymop.servicel.ServiceEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceEntityController {

    private final ServiceEntityService service;

    @GetMapping
    public List<ServiceEntity> listAll() {
        return service.getAllServices();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceEntity> getOne(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getServiceById(id));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{categoryId}")
    public ResponseEntity<ServiceEntity> create(@PathVariable Long categoryId, @RequestBody ServiceEntity newService) {
        ServiceEntity saved = service.createService(newService, categoryId);
        return ResponseEntity.created(URI.create("/api/services/" + saved.getServiceId())).body(saved);
    }



    @PutMapping("/{id}/{categoryId}")
    public ResponseEntity<?> update(@PathVariable Long id, @PathVariable Long categoryId, @RequestBody ServiceEntity updatedService) {
        try {
            ServiceEntity updated = service.updateService(id, updatedService, categoryId);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.deleteService(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }
}
