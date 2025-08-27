package com.example.inventory.config;

import com.example.inventory.property.SwaggerProps;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.service.ProductService;
import com.example.inventory.service.ProductServiceImpl;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Autowired
    private SwaggerProps swaggerProps;

    @Autowired
    ProductRepository productRepository;

    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(swaggerProps.getTitle())
                        .version(swaggerProps.getVersion())
                        .description(swaggerProps.getDescription())
                        .contact(new Contact()
                                .name(swaggerProps.getContactName())
                                .email(swaggerProps.getContactEmail()))
                        .license(new License()
                                .name(swaggerProps.getLicenseName())
                                .url(swaggerProps.getLicenseUrl())));
    }

    @Bean
    public ProductService buildProductService() {
        return new ProductServiceImpl(productRepository);
    }

}