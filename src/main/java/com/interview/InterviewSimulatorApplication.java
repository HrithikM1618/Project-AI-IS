package com.interview;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.awt.Desktop;
import java.net.URI;

@SpringBootApplication
public class InterviewSimulatorApplication {
    public static void main(String[] args) {
        SpringApplication.run(InterviewSimulatorApplication.class, args);
    }

    @Bean
    public CommandLineRunner openBrowser() {
        return args -> {
            String url = "http://localhost:8080/login";
            // Important: Standard Spring Boot is headless by default
            System.setProperty("java.awt.headless", "false");

            try {
                if (Desktop.isDesktopSupported() &&
                        Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                    Desktop.getDesktop().browse(new URI(url));
                    System.out.println("Browser opened automatically to: " + url);
                } else {
                    // Fallback for Windows if Desktop is not supported
                    new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", url).start();
                    System.out.println("Browser opened via fallback command to: " + url);
                }
            } catch (Exception e) {
                System.err.println("Could not open browser automatically: " +
                        e.getMessage());
                // Don't rethrow, let the app stay running
            }
        };
    }

}