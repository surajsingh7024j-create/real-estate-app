package com.landandplot.real_estate.Firebase;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Configuration
public class FirebaseConfig {

    @Bean
    public FirebaseApp firebaseApp() throws IOException {

        // Check if Firebase is already initialized
        if (!FirebaseApp.getApps().isEmpty()) {
            return FirebaseApp.getInstance();
        }

        // Get credentials file path from Render
        String credentialsPath =
                System.getenv("GOOGLE_APPLICATION_CREDENTIALS");

        if (credentialsPath == null ||
                credentialsPath.isBlank()) {
            throw new IllegalStateException(
                    "Firebase service account configuration missing"
            );
        }

        // Read Firebase service account JSON
        try (InputStream input =
                     Files.newInputStream(Path.of(credentialsPath))) {

            FirebaseOptions options =
                    FirebaseOptions.builder()
                            .setCredentials(
                                    GoogleCredentials.fromStream(input)
                            )
                            .build();

            return FirebaseApp.initializeApp(options);
        }
    }
}