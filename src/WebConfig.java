package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Intercepta todas las rutas bajo el prefijo /api/
        registry.addMapping("/api/**")
                // Define explícitamente el origen permitido (la URL donde corre Vue)
                .allowedOrigins("http://localhost:5173")
                // Métodos HTTP autorizados para la manipulación de recursos
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // Permite el envío de metadatos y encabezados en la petición
                .allowedHeaders("*")
                // Habilita el manejo de credenciales o cookies de sesión si fuese necesario
                .allowCredentials(true);
    }
}