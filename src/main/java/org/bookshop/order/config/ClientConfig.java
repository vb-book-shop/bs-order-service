package org.bookshop.order.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ClientConfig {

  @Bean
  WebClient webClient(ClientProperties clientProps, WebClient.Builder webClientBuilder) {
    return webClientBuilder
        .baseUrl(clientProps.catalogServiceUri().toString())
        .build();
  }
}
