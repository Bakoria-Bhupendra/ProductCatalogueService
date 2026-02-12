package com.pcservice.productcatalogueservice.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    /* In config, spring create lib object and keep it to manage its lifecycle */

    /* Create the object and run the method and save as bean */
    @Bean
    public RestTemplate creatRestTemplate() {
        return new RestTemplate();
    }
}
