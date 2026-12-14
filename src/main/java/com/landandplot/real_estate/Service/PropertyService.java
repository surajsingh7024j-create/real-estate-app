package com.landandplot.real_estate.Service;

import com.landandplot.real_estate.Entity.PropertyEntity;
import com.landandplot.real_estate.Repository.PropertyRepository;
import com.landandplot.real_estate.dto.CreatePropertyRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public List<PropertyEntity> getAllProperties() {
        return propertyRepository.findAll();
    }

    public PropertyEntity getPropertyById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Property not found: " + id));
    }

    @Transactional
    public PropertyEntity createProperty(
            CreatePropertyRequest request) {

        PropertyEntity property = PropertyEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .propertyType(request.getPropertyType())
                .price(new BigDecimal(request.getPrice()))
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .areaSqFt(new Double(request.getArea()))
                .imageUrl(request.getImageUrl())
                .build();

        return propertyRepository.save(property);
    }

    public List<PropertyEntity> getPropertiesByCity(String city) {
        return propertyRepository.findByCityIgnoreCase(city);
    }

    @Transactional
    public void deleteProperty(Long id) {
        PropertyEntity property = getPropertyById(id);
        propertyRepository.delete(property);
    }
}