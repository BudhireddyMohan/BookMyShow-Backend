package com.bookMyShow.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class ApplicationConfig {




	private final CustomUserDetailsServices userdetails;

	ApplicationConfig(CustomUserDetailsServices userdetails){
		this.userdetails=userdetails;
	}




	@Bean
	public PasswordEncoder passwordencoder() {
		return new BCryptPasswordEncoder();
	}






	@Bean
	public AuthenticationProvider authentiactionProvider() {
	   DaoAuthenticationProvider provider =new DaoAuthenticationProvider(userdetails);

	   provider.setPasswordEncoder(passwordencoder());

	   return provider;
	}












}
