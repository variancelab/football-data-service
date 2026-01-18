package io.github.variancelab.football.data.properties;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.Duration;
import java.util.Map;

import static java.util.Objects.nonNull;

public record RestClientSettings(
        @NotNull Duration connectionRequestTimeout,
        @NotNull @NotEmpty Map<String, String> httpHeaders,
        @Valid RetrySettings retrySettings
) {

    public RestClientSettings {
        httpHeaders = Map.copyOf(
                nonNull(httpHeaders) ? httpHeaders : Map.of()
        );
    }

}
