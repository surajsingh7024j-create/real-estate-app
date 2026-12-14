package com.landandplot.real_estate.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "inquiries")
@NoArgsConstructor
@AllArgsConstructor
public class InquiryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
     private String name;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String phone;
    @Column(nullable = false)
    private String address;
    private String city;
    @ManyToOne
    @JoinColumn(name = "property_id")
     private PropertyEntity property;
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private UserEntity owner;
    LocalDateTime dateTime;
}
