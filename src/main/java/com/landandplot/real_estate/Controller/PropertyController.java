package com.landandplot.real_estate.Controller;

import com.landandplot.real_estate.Entity.PropertyEntity;
import com.landandplot.real_estate.Service.PropertyService;
import com.landandplot.real_estate.dto.CreatePropertyRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    // Get all properties
    @GetMapping
    public ResponseEntity<List<PropertyEntity>> getAllProperties() {
        return ResponseEntity.ok(
                propertyService.getAllProperties()
        );
    }

    // Get property by ID
    @GetMapping("/{id}")
    public ResponseEntity<PropertyEntity> getPropertyById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                propertyService.getPropertyById(id)
        );
    }

    // Create property
    @PostMapping
    public ResponseEntity<PropertyEntity> createProperty(
            @RequestBody CreatePropertyRequest request) {

        return ResponseEntity.ok(
                propertyService.createProperty(request)
        );
    }

    // Search properties by city
    @GetMapping("/city/{city}")
    public ResponseEntity<List<PropertyEntity>> getByCity(
            @PathVariable String city) {

        return ResponseEntity.ok(
                propertyService.getPropertiesByCity(city)
        );
    }

    // Delete property
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(
            @PathVariable Long id) {

        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
}