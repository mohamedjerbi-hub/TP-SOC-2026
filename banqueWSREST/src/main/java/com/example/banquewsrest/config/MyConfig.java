package com.example.banquewsrest.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.example.banquewsrest.web.CompteJAXRSAPI;

@Configuration
public class MyConfig {
    @Bean // ← décommenté pour désactiver Jersey
    public ResourceConfig jerseyConfig() {
        return new ResourceConfig().register(CompteJAXRSAPI.class);
    }
}
