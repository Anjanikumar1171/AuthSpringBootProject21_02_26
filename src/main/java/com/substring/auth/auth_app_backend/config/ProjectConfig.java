package com.substring.auth.auth_app_backend.config;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {


    @Bean
    public ModelMapper ModelMapper(){

        return new ModelMapper();
    }
}
