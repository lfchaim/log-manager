package br.com.whs.security;

import java.util.List;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import io.quarkus.security.UnauthorizedException;
import jakarta.ws.rs.container.ContainerRequestContext;
import org.jboss.resteasy.reactive.server.ServerRequestFilter;

public class ApiKeyFilter {

    private static final String HEADER_NAME = "X-API-Key";

    @ConfigProperty(name = "app.api-keys")
    List<String> validKeys;

    @ServerRequestFilter(preMatching = true)
    public void filter(ContainerRequestContext requestContext) {
        String apiKey = requestContext.getHeaderString(HEADER_NAME);

        if (apiKey == null || apiKey.isBlank() || !validKeys.contains(apiKey)) {
            throw new UnauthorizedException("API Key inválida ou ausente");
        }
    }
}