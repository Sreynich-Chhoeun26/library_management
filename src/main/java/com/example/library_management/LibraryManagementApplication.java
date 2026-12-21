package com.example.library_management;

import com.example.library_management.entity.User;
import com.example.library_management.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class LibraryManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementApplication.class, args);
	}

	// --- THIS IS THE NEW PART THAT FIXES YOUR LOGIN ---
	@Bean
	public CommandLineRunner demoData(UserRepository userRepo, PasswordEncoder passwordEncoder) {
		return args -> {
			// Check if admin user exists
			if (userRepo.findByUsername("admin").isEmpty()) {
				User admin = new User();
				admin.setUsername("admin");
				admin.setPassword(passwordEncoder.encode("admin"));
				admin.setRole("ADMIN");
				userRepo.save(admin);
				System.out.println("✅ ADMIN USER CREATED: admin / admin");
			}
		};
	}
}