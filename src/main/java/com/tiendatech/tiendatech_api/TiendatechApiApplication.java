package com.tiendatech.tiendatech_api;

import com.tiendatech.tiendatech_api.model.Role;
import com.tiendatech.tiendatech_api.model.Usuario;
import com.tiendatech.tiendatech_api.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TiendatechApiApplication {
	public static void main(String[] args) {
		SpringApplication.run(TiendatechApiApplication.class, args);
	}

	@Bean
	public CommandLineRunner init(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (usuarioRepository.findByEmail("admin@tiendatech.com").isEmpty()) {
				Usuario admin = new Usuario();
				admin.setNombre("Administrador");
				admin.setEmail("admin@tiendatech.com");
				admin.setPassword(passwordEncoder.encode("admin123"));
				admin.setRole(Role.ROLE_ADMIN);
				usuarioRepository.save(admin);
				System.out.println(" Usuario ADMIN creado: admin@tiendatech.com / admin123");
			}
		};
	}
}