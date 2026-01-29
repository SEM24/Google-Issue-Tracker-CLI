package com.spreadsheet.config;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;

@Configuration
public class GoogleSheetsConfig {
    @Value("${google.sheets.credentials-path}")
    private String credPath;

    @Bean
    public Sheets sheetsService() throws IOException, GeneralSecurityException {
        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream(credPath);

        if (is == null) {
            throw new IllegalStateException("Credentials file not found: " + credPath);
        }

        GoogleCredentials credentials = GoogleCredentials.fromStream(is)
                .createScoped(Collections.singleton(SheetsScopes.SPREADSHEETS));
        return new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials)
        ).setApplicationName("Issue Tracker").build();
    }
}
