package com.example.rest02.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.rest02.jwt.JwtAuthFilter;

@Configuration
public class FilterConfig {

	private final JwtAuthFilter jwtAuthFilter;
	
	public FilterConfig(JwtAuthFilter jwtAuthFilter) {
		this.jwtAuthFilter = jwtAuthFilter;
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public FilterRegistrationBean<JwtAuthFilter> jwtFilter(){
		FilterRegistrationBean<JwtAuthFilter> bean = new FilterRegistrationBean<>();
		bean.setFilter(jwtAuthFilter);
		bean.addUrlPatterns("/api/*");
		bean.setOrder(1);
		return bean;
	}
}