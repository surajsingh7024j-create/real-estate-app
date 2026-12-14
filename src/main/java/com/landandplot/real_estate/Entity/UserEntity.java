package com.landandplot.real_estate.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    private Long id;
    private String name;
    private String email;
    private String password;
    @Column(name = "role")
    private String role;
    @Column(unique = true,name = "phone_number")
    private String phoneNumber;
    @Column(unique = true,name = "city")
    private String city;
    private String profilepicUrl;
    @Column(unique = true,name = "otp")
    private String otp;
    int totalPosts;
    int totalInquiries;
    Boolean isVerified;
    LocalDateTime  createdAt;
    LocalDateTime updatedAt;
}
