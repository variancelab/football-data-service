package io.github.variancelab.football.data.config.resilience;

import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;
import io.github.variancelab.football.data.client.ClientErrorException;
import io.github.variancelab.football.data.properties.AppProperties;
import io.github.variancelab.football.data.properties.RetrySettings;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class RetryConfiguration {

    private AppProperties appProperties;

    @Bean
    public Retry scrapingClientRetrySettings() {
        RetrySettings retrySettings = appProperties.restClientSettings().retrySettings();

        RetryConfig config = RetryConfig.custom()
                .maxAttempts(retrySettings.maxAttempts())
                .waitDuration(retrySettings.waitDuration())
                .ignoreExceptions(ClientErrorException.class)
                .build();

        return Retry.of("scrapingClient", config);
    }

}
