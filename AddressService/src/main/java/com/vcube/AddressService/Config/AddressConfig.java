package com.vcube.AddressService.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AddressConfig {
	@Bean
	ModelMapper getModelMapper() {
		return new ModelMapper();
	}
}
