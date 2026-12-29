package com.DayspringRoyale.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.DayspringRoyale.Model.Staff;
import com.DayspringRoyale.Model.SystemRole;
import com.DayspringRoyale.Model.User;
import com.DayspringRoyale.Repository.StaffRepo;
import com.DayspringRoyale.Repository.UserRepo;

import java.util.Set;

@Configuration
public class AdminBootstrapConfig {
	
	@Autowired
	StaffRepo staffRepo;

    @Bean
    CommandLineRunner seedFirstAdmin(
            UserRepo repo,
            @Value("${app.admin.password}") String adminPassword) {
        return args -> {
            if (repo.count() == 0) {
            	
            	Staff staff = new Staff();
            	staff.setFirstname("Udobi");
            	staff.setLastname("Ifeyinwa");
            	staffRepo.save(staff);
            	
                User admin = new User();
                admin.setStaff(staff);
                admin.setUsername("udobiifeyinwa@dayspringroyale.com");
                admin.setPassword(new BCryptPasswordEncoder(12).encode(adminPassword));
                admin.setRole(Set.of(SystemRole.SUPER_ADMIN));
                repo.save(admin);
            }
        };
    }
}