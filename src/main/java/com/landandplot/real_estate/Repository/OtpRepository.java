package com.landandplot.real_estate.Repository;

import com.landandplot.real_estate.Entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository
        extends JpaRepository<OtpEntity, Long> {

    Optional<OtpEntity> findByPhoneNumberIgnoreCase(String phoneNumber);

    void deleteByPhoneNumberIgnoreCase(String phoneNumber);

}