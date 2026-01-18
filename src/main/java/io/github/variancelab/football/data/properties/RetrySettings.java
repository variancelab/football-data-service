package io.github.variancelab.football.data.properties;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.Duration;

public record RetrySettings (
        @PositiveOrZero int maxAttempts,
        @NotNull Duration waitDuration){}
