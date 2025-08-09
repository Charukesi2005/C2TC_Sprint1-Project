package com.tnif.placementmanagement.controller;

import com.tnif.placementmanagement.entity.Placement;
import com.tnif.placementmanagement.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/placements")
public class PlacementController {

    @Autowired
    private PlacementService service;

    @GetMapping
    public List<Placement> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Placement> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Placement> create(@RequestBody Placement placement) {
        Placement saved = service.create(placement);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Placement> update(@PathVariable Long id, @RequestBody Placement placement) {
        return service.update(id, placement)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        if (deleted) return ResponseEntity.ok("Deleted id " + id);
        return ResponseEntity.notFound().build();
    }
}
