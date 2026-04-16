package com.lumina.config;

import com.lumina.entity.College;
import com.lumina.repository.CollegeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initColleges(CollegeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                List<College> colleges = Arrays.asList(
                    new College("Sharda University", "Sharda University", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Galgotias University", "Galgotias University", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Galgotias College of Engineering and Technology", "GCET", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Noida Institute of Engineering and Technology (NIET)", "NIET", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("GL Bajaj Institute of Technology and Management", "GL Bajaj", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Greater Noida Institute of Technology (GNIOT)", "GNIOT", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Birla Institute of Management Technology (BIMTECH)", "BIMTECH", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Bennett University", "Bennett University", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Shiv Nadar University (SNU)", "SNU", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("IILM University", "IILM University", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Gautam Buddha University", "GBU", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Accurate Institute of Management and Technology", "Accurate", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("IIMT Group of Colleges", "IIMT", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("ITS Engineering College", "ITS", "Uttar Pradesh", "Gautam Buddha Nagar"),
                    new College("Lloyd Institute of Engineering and Technology", "Lloyd", "Uttar Pradesh", "Gautam Buddha Nagar")
                );
                repository.saveAll(colleges);
                System.out.println(">>> Initialized " + colleges.size() + " colleges in the database.");
            }
        };
    }
}
