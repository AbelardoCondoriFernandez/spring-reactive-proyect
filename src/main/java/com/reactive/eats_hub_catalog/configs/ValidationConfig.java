package com.reactive.eats_hub_catalog.configs;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Objects;


@Configuration
public class ValidationConfig {

    private ValidatorFactory validatorFactory;

    @Bean
    public Validator validator() {
    this.validatorFactory = Validation.buildDefaultValidatorFactory();
    return this.validatorFactory.getValidator();
    }

    public void  destroy() {
        if (Objects.nonNull(this.validatorFactory)) {
            this.validatorFactory.close();
        }
    }
}
