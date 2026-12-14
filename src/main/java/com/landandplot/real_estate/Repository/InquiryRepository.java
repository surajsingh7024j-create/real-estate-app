package com.landandplot.real_estate.Repository;

import com.landandplot.real_estate.Entity.InquiryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InquiryRepository extends JpaRepository<InquiryEntity,Long> {
    List<InquiryEntity> findByOwner_Id(Long userId);
    List<InquiryEntity> findByProperty_Id(Long propertyId);
    List<InquiryEntity> findByOwner_IdAndProperty_Id(Long userId, Long propertyId);
    List<InquiryEntity> findByEmailIgnoreCase(String email);
    List<InquiryEntity> findAllByOrderByIdDesc();
}
