package com.happymop.happymop.servicel;

import com.happymop.happymop.entity.Admin;
import com.happymop.happymop.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepo;

    public List<Admin> getAllAdmins() {
        return adminRepo.findAll();
    }

    public Admin getAdminById(Long id) {
        return adminRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
    }

    public Admin addAdmin(Admin admin) {
        return adminRepo.save(admin);
    }

    public Admin updateAdmin(Long id, Admin updatedAdmin) {
        Admin admin = getAdminById(id);
        admin.setUsername(updatedAdmin.getUsername());
        admin.setPassword(updatedAdmin.getPassword());
        admin.setEmail(updatedAdmin.getEmail());
        admin.setRole(updatedAdmin.getRole());
        return adminRepo.save(admin);
    }

    public void deleteAdmin(Long id) {
        if (!adminRepo.existsById(id)) {
            throw new RuntimeException("Admin not found with id: " + id);
        }
        adminRepo.deleteById(id);
    }
}
