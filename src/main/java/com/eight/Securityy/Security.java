package com.eight.Securityy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.eight.Service.CustomWorkerDetailsService;
import com.eight.Service.JWTFIlter;

@Configuration

@EnableAutoConfiguration

public class Security
{
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	
	@Autowired
	JWTFIlter filter;
	
	@Autowired
	CustomWorkerDetailsService customWorkerDetailsService;
	
	
	@Bean
	public DaoAuthenticationProvider authManager()
	{
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(customWorkerDetailsService);
		
		provider.setPasswordEncoder(encoder());
		
		return provider;
	}
	
	
	@Bean
	public AuthenticationManager authManager2(AuthenticationConfiguration auth)
	{
		return auth.getAuthenticationManager();
	}
	
	
	@Bean
	public SecurityFilterChain fl(HttpSecurity http) throws   Exception
	{
		http.csrf(csrf->csrf.disable() );
		
		http.authorizeHttpRequests(auth ->
		{
			auth.requestMatchers("/create").permitAll()
			
//  .requestMatchers("/welcome").permitAll()

.requestMatchers("/authenticate").permitAll()
			
			.requestMatchers("/welcome").hasAnyRole("USER","ADMIN")
			
			
			.requestMatchers("/user").hasRole("USER")
			
			.requestMatchers("/admin").hasAnyRole("USER","ADMIN")
			
			.anyRequest().authenticated();
		} )
		.httpBasic(Customizer.withDefaults() )
		.formLogin(form->form.permitAll()).addFilterBefore(filter,
                UsernamePasswordAuthenticationFilter.class);
;
		
		return http.build() ;
		
	}
}
