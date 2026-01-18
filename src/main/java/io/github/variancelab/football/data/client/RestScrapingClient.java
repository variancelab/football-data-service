package io.github.variancelab.football.data.client;

import io.github.resilience4j.retry.Retry;
import io.github.variancelab.football.data.properties.AppProperties;
import io.github.variancelab.football.data.properties.RestClientSettings;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import static org.springframework.http.HttpHeaders.USER_AGENT;

@Slf4j
@Component
public class RestScrapingClient implements ScrapingClient {

    private final RestClient restClient;
    private final Retry retry;

    public RestScrapingClient(RestClient.Builder restClientBuilder,
                              AppProperties appProperties,
                              Retry scrapingClientRetrySettings
    ) {
        RestClientSettings settings = appProperties.restClientSettings();
        restClient = restClientBuilder
                .defaultHeader(USER_AGENT, settings.httpHeaders().get(USER_AGENT))
                .build();
        retry = scrapingClientRetrySettings;
    }

    public String fetchHtml(String url) {
        return Retry.decorateSupplier(retry, () -> doFetch(url)).get();
    }

    private String doFetch(String url) {
        return restClient.get()
                .uri(url)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (httpRequest, clientHttpResponse) -> {
                    throw new ClientErrorException(clientHttpResponse.getStatusCode());
                })
                .body(String.class);
    }

}
