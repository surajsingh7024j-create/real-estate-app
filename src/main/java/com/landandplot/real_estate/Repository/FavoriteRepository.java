package com.landandplot.real_estate.Repository;
import com.landandplot.real_estate.Entity.FavoriteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository
        extends JpaRepository<FavoriteEntity, Long> {

    List<FavoriteEntity> findByOwner_Id(Long ownerId);

    Optional<FavoriteEntity> findByOwner_IdAndProperty_Id(
            Long ownerId, Long propertyId);

    boolean existsByOwner_IdAndProperty_Id(
            Long ownerId, Long propertyId);

    void deleteByOwner_IdAndProperty_Id(
            Long ownerId, Long propertyId);

    List<FavoriteEntity> findByProperty_Id(Long propertyId);
}