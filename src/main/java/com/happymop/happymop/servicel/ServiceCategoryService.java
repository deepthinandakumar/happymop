package com.happymop.happymop.servicel;

import com.happymop.happymop.entity.ServiceCategory;
import com.happymop.happymop.repository.ServiceCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceCategoryService {

    private final ServiceCategoryRepository repo;

    public List<ServiceCategory> getAllCategories() {
        return repo.findAll();
    }

    public ServiceCategory getCategoryById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    public ServiceCategory createCategory(ServiceCategory category) {
        return repo.save(category);
    }

    public ServiceCategory updateCategory(Long id, ServiceCategory category) {
        ServiceCategory existing = getCategoryById(id);
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());
        return repo.save(existing);
    }

    public void deleteCategory(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Category not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
