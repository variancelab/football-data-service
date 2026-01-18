package io.github.variancelab.football.data.config.restclient;

import io.github.variancelab.football.data.properties.AppProperties;
import io.github.variancelab.football.data.properties.RestClientSettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.*;
import org.springframework.web.client.RestClient;
import java.net.http.HttpClient;
import java.util.List;

@Configuration
public class RestClientConfiguration {

    @Bean
    RestClient.Builder restClientBuilder(AppProperties appProperties, List<ClientHttpRequestInterceptor> interceptors) {
        RestClientSettings settings = appProperties.restClientSettings();

        return RestClient.builder()
                .requestFactory(requestFactory(settings))
                .requestInterceptors(interceptorList -> interceptorList.addAll(interceptors));
    }

    private ClientHttpRequestFactory requestFactory(RestClientSettings settings) {
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(settings.connectionRequestTimeout())
                .build();
        return new JdkClientHttpRequestFactory(httpClient);
    }

}
