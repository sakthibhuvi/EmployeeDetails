package SakthiSpring.Employeedetails;

import java.beans.BeanProperty;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import SakthiSpring.Employeedetails.CustomerService.CustomService;
import SakthiSpring.Employeedetails.JwtFilter.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private JwtFilter jwtfilter;
	@Bean
	public  SecurityFilterChain SecurityConfig(HttpSecurity https) throws Exception {
		
		https.authorizeHttpRequests(authz->
			authz.requestMatchers(HttpMethod.POST,"api/user").permitAll().requestMatchers("/api/user/**").authenticated()
			.anyRequest().permitAll());
		
		//https.formLogin(form->form.permitAll().defaultSuccessUrl("/dashboard"));
		https.csrf(csrf->csrf.disable());
		https.sessionManagement(sess->sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class);
		return https.build();
		
	}
	@Bean
	public UserDetailsService userdetailservice() {
		
	
		
	return new CustomService();
	}
	
	
	@Bean
	public  DaoAuthenticationProvider authprovider() {
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
		provider.setUserDetailsService(userdetailservice());;;
		provider.setPasswordEncoder(passwordencoder());
		return provider;
	}
	@Bean
	public AuthenticationManager authenticationmanager() {
		return new ProviderManager(List.of(authprovider()));
		
	}
	@Bean
	public PasswordEncoder passwordencoder() {
		
		return new BCryptPasswordEncoder();
	}
	
	
	
	

}
