package com.landandplot.real_estate.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "favorites",uniqueConstraints = @UniqueConstraint(columnNames ={"user_id,property_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FavoriteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
    @ManyToOne
    @JoinColumn(name = "owner_id",nullable = false)
    private UserEntity owner;
    @ManyToOne
    @JoinColumn(name = "property_id", nullable = false)
   private PropertyEntity property;
    LocalDateTime dateTime;
}
