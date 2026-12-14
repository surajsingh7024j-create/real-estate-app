package com.landandplot.real_estate.Repository;

import com.landandplot.real_estate.Entity.PropertyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PropertyRepository extends JpaRepository<PropertyEntity,Long> {
  Optional<PropertyEntity> findById(Long propertyId);
    List<PropertyEntity> findByCityIgnoreCase(String city);
    List<PropertyEntity> findByStateIgnoreCase(String state);
    List<PropertyEntity> findByPropertyTypeIgnoreCase(String propertyType);
    List<PropertyEntity> findByPriceBetween(BigDecimal lowPrice, BigDecimal highPrice);
    List<PropertyEntity> findByCityIgnoreCaseAndPropertyTypeIgnoreCase( String city, String propertyType);
    List<PropertyEntity> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description);
    List<PropertyEntity> findAllByOrderByCreatedAtDesc();
    boolean existsById(Long propertyId);

}
