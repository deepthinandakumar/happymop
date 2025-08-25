package com.happymop.happymop.servicel;

import com.happymop.happymop.entity.ServiceCategory;
import com.happymop.happymop.entity.ServiceEntity;
import com.happymop.happymop.repository.ServiceCategoryRepository;
import com.happymop.happymop.repository.ServiceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceEntityService {

    private final ServiceEntityRepository repo;
    private final ServiceCategoryRepository categoryRepo;

    public List<ServiceEntity> getAllServices() {
        return repo.findAll();
    }

    public ServiceEntity getServiceById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));
    }

    public ServiceEntity createService(ServiceEntity service, Long categoryId) {
        ServiceCategory category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        service.setCategory(category);
        return repo.save(service);
    }

    public ServiceEntity updateService(Long id, ServiceEntity newService, Long categoryId) {
        ServiceEntity existing = getServiceById(id);
        ServiceCategory category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));

        existing.setTitle(newService.getTitle());
        existing.setDescription(newService.getDescription());
        existing.setPricePerUnit(newService.getPricePerUnit());
        existing.setCategory(category);

        return repo.save(existing);
    }

    public void deleteService(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Service not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
