package com.spreadsheet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpreadsheetGoogleCrudApplication {
    public static void main(String[] args) {
        System.exit(SpringApplication.exit(
                SpringApplication.run(SpreadsheetGoogleCrudApplication.class, args)
        ));
    }
}
