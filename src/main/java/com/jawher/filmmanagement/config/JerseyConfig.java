package com.jawher.filmmanagement.config;

import com.jawher.filmmanagement.controller.UserController;
import com.jawher.filmmanagement.controller.CategoryController;
import com.jawher.filmmanagement.controller.FilmController;
import com.jawher.filmmanagement.controller.AuthController;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

@Component
public class JerseyConfig extends ResourceConfig {

    public JerseyConfig() {
        // Register your JAX-RS controllers
        register(UserController.class);
        register(CategoryController.class);
        register(FilmController.class);
        register(AuthController.class);

        // Register CORS filter
        register(CorsFilter.class);

        // Enable Jackson for JSON
        packages("com.jawher.filmmanagement.controller");
    }
}


