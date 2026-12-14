package com.landandplot.real_estate.Controller;

import com.landandplot.real_estate.Entity.FavoriteEntity;
import com.landandplot.real_estate.Entity.PropertyEntity;
import com.landandplot.real_estate.Entity.UserEntity;
import com.landandplot.real_estate.Repository.FavoriteRepository;
import com.landandplot.real_estate.Repository.PropertyRepository;
import com.landandplot.real_estate.Repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    private final FavoriteRepository favoriteRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public FavoriteController(
            FavoriteRepository favoriteRepository,
            PropertyRepository propertyRepository,
            UserRepository userRepository) {

        this.favoriteRepository = favoriteRepository;
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    // Get user's favorites
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FavoriteEntity>> getFavorites(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                favoriteRepository.findByOwner_Id(userId)
        );
    }

    // Add property to favorites
    @PostMapping("/{userId}/{propertyId}")
    public ResponseEntity<?> addFavorite(
            @PathVariable Long userId,
            @PathVariable Long propertyId) {

        // 1. Check whether user exists
        if (!userRepository.existsById(userId)) {
            return ResponseEntity.notFound().build();
        }

        // 2. Check whether property exists
        if (!propertyRepository.existsById(propertyId)) {
            return ResponseEntity.notFound().build();
        }

        // 3. Prevent duplicate favorites
        if (favoriteRepository.existsByOwner_IdAndProperty_Id(
                userId, propertyId)) {
            return ResponseEntity.badRequest()
                    .body("Property already added to favorites");
        }

        // 4. Fetch user and property
        UserEntity user = userRepository.findById(userId)
                .orElseThrow();

        PropertyEntity property = propertyRepository
                .findById(propertyId)
                .orElseThrow();

        // 5. Create favorite
        FavoriteEntity favorite = FavoriteEntity.builder()
                .owner(user)
                .property(property)
                .build();

        // 6. Save favorite
        FavoriteEntity savedFavorite =
                favoriteRepository.save(favorite);

        return ResponseEntity.ok(savedFavorite);
    }



    // Remove favorite
    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeFavorite(
            @PathVariable Long userId,
            @PathVariable Long propertyId) {

        favoriteRepository.deleteByOwner_IdAndProperty_Id(
                userId, propertyId
        );

        return ResponseEntity.noContent().build();
    }
}