package com.ride.mailservice.config;

import com.ride.mailservice.seeder.Seeder;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@AllArgsConstructor
public class SeederRunner {
    private final List<Seeder> seeders;

    @Bean
    public CommandLineRunner runSeeders() {
        return args -> {
            for (Seeder seeder : seeders) {
                seeder.seed();
            }
        };
    }
}
