package com.happymop.happymop.servicel;

import com.happymop.happymop.entity.Provider;
import com.happymop.happymop.repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProviderService {

    private final ProviderRepository repo;

    public List<Provider> getAllProviders() {
        return repo.findAll();
    }

    public Provider getProviderById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Provider not found with id: " + id));
    }

    public Provider createProvider(Provider provider) {
        return repo.save(provider);
    }

    public Provider updateProvider(Long id, Provider provider) {
        Provider existing = getProviderById(id);
        existing.setServicesOffered(provider.getServicesOffered());
        existing.setBackgroundCheckStatus(provider.getBackgroundCheckStatus());
        existing.setRating(provider.getRating());
        return repo.save(existing);
    }

    public void deleteProvider(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Provider not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
