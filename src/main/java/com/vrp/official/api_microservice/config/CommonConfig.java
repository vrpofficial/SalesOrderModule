package com.vrp.official.api_microservice.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class CommonConfig {
	
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	};
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
//	@Bean
//	public MessageSource messageSource() {
//		ReloadableResourceBundleMessageSource reloadableResourceBundleMessageSource = new ReloadableResourceBundleMessageSource();
//		
//		reloadableResourceBundleMessageSource.setBasename("classpath:CustomProps");
//		reloadableResourceBundleMessageSource.setDefaultEncoding("UTF-8");
//		
//		return reloadableResourceBundleMessageSource;
//	}
	
//	@Bean
//	public LocalValidatorFactoryBean validator(MessageSource messageSource) {
//	   LocalValidatorFactoryBean bean = new LocalValidatorFactoryBean();
//	   bean.setValidationMessageSource(messageSource);
//	   return bean;
//	}
	
}
