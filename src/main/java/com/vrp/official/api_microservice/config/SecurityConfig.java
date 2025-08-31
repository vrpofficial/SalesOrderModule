package com.vrp.official.api_microservice.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import com.vrp.official.api_microservice.security.CustomUserService;
import com.vrp.official.api_microservice.security.JwtAuthenticationFilter;
import com.vrp.official.api_microservice.security.JwtAuthenticationPoint;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig /* extends WebSecurityConfigurerAdapter */{
	
	@Autowired private CustomUserService userService;
//	@Autowired private PasswordEncoder bCryptEncoder;
	
	@Autowired JwtAuthenticationPoint authEntryPoint;
	
	@Bean
	public JwtAuthenticationFilter jwtFilter() {
		return new JwtAuthenticationFilter();
	}
	
//	@Override
//	protected void configure(HttpSecurity http) throws Exception {
//		
//		http
//			.csrf().disable()
//			.exceptionHandling()
//			.authenticationEntryPoint(authEntryPoint)
//			.and()
//			.sessionManagement()
//			.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//			.and()
//			.authorizeRequests()
//			.antMatchers(HttpMethod.GET,"api/**").permitAll()
//			.antMatchers("/api/auth/**").permitAll()
//			.antMatchers("/v3/api-docs/**").permitAll()
//			.antMatchers("/swagger-ui/**").permitAll()
//			.antMatchers("/swagger-resources/**").permitAll()
//			.antMatchers("/swagger-ui.html").permitAll()
//			.antMatchers("/webjars/**").permitAll()
//			.anyRequest()
//			.authenticated();
////			.and()
////			.httpBasic();
//		
//		http.addFilterBefore(jwtFilter(), UsernamePasswordAuthenticationFilter.class);
//	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
		
		httpSecurity
			.csrf().disable()
			.exceptionHandling()
			.authenticationEntryPoint(authEntryPoint)
			.and()
			.sessionManagement()
			.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
			.and()
			.authorizeRequests()
			.antMatchers(HttpMethod.GET,"api/**").permitAll()
			.antMatchers("/api/auth/**").permitAll()
			.antMatchers("/v3/api-docs/**").permitAll()
			.antMatchers("/swagger-ui/**").permitAll()
			.antMatchers("/swagger-resources/**").permitAll()
			.antMatchers("/swagger-ui.html").permitAll()
			.antMatchers("/webjars/**").permitAll()
			.anyRequest()
			.authenticated()
			.and()
			.userDetailsService(userService);
//		.and()
//		.httpBasic();
	
		httpSecurity.addFilterBefore(jwtFilter(), UsernamePasswordAuthenticationFilter.class);
		
		return httpSecurity.build();
	}
	
	@Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
	
//	@Bean
//	public AuthenticationProvider authenticationProvider() {
//		
//		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
//        authProvider.setUserDetailsService(userService);
//        authProvider.setPasswordEncoder(passwordEncoder());
//        
//        return authProvider;
//		
//	}
	
//	@Bean
//    public AuthenticationManager authenticationManager(UserDetailsService customUserDetailsService) {
//
//        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
//        authProvider.setUserDetailsService(userService);
//        authProvider.setPasswordEncoder(passwordEncoder());
//
//        List<AuthenticationProvider> providers =  List.of(authProvider);
//
//        return new ProviderManager(providers);
//    }
	
//	@Override
//	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//		
//		auth.userDetailsService(userService).passwordEncoder(bCryptEncoder);
//	}
	
//	@Override
//	@Bean
//	public AuthenticationManager authenticationManagerBean() throws Exception {
//		
//		return super.authenticationManagerBean();
//	}
	
//	@Override
//	@Bean
//	protected UserDetailsService userDetailsService() {
//		
//		UserDetails vrp = User
//				.builder()
//				.username("vabesh")
//				.password(passwordEncoder()
//						.encode("Vabesh@1234"))
//				.roles("ADMIN")
//				.build();
//		
//		return new InMemoryUserDetailsManager(vrp);
//	}
}
