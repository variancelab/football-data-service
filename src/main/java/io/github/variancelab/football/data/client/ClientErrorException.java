package io.github.variancelab.football.data.client;

import lombok.Getter;
import org.springframework.http.HttpStatusCode;

@Getter
public class ClientErrorException extends RuntimeException  {

    private final HttpStatusCode statusCode;

    public ClientErrorException(HttpStatusCode statusCode) {
        super("Client error: " + statusCode);
        this.statusCode = statusCode;
    }

    public ClientErrorException(HttpStatusCode statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

}
