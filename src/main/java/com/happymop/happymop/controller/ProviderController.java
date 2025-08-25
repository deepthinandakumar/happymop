package com.happymop.happymop.controller;

import com.happymop.happymop.entity.Provider;
import com.happymop.happymop.servicel.ProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
public class ProviderController {

    private final ProviderService service;

    @GetMapping
    public List<Provider> listAll() {
        return service.getAllProviders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Provider> getOne(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getProviderById(id));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Provider> create(@RequestBody Provider provider) {
        Provider saved = service.createProvider(provider);
        return ResponseEntity.created(URI.create("/api/providers/" + saved.getProviderId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Provider provider) {
        try {
            Provider updated = service.updateProvider(id, provider);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.deleteProvider(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }
}
