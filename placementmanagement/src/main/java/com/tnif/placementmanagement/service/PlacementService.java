package com.tnif.placementmanagement.service;

import com.tnif.placementmanagement.entity.Placement;
import com.tnif.placementmanagement.repository.PlacementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlacementService {

    @Autowired
    private PlacementRepository repo;  // This will now be injected by Spring

    public List<Placement> getAll() {
        return repo.findAll();
    }

    public Optional<Placement> getById(Long id) {
        return repo.findById(id);
    }

    public Placement create(Placement p) {
        return repo.save(p);
    }

    public Optional<Placement> update(Long id, Placement updated) {
        return repo.findById(id).map(existing -> {
            existing.setCompanyName(updated.getCompanyName());
            existing.setJobRole(updated.getJobRole());
            existing.setPackageOffered(updated.getPackageOffered());
            existing.setDriveDate(updated.getDriveDate());
            existing.setLocation(updated.getLocation());
            return repo.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
