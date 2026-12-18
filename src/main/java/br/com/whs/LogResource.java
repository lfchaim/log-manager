package br.com.whs;


import java.util.Map;
import java.util.UUID;

import org.jboss.logging.Logger;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.whs.dto.LogRequest;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/v1")
public class LogResource {

	private static final Logger log =
            Logger.getLogger(LogResource.class);

    @POST
    @Path("/console")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, String> logConsole(
            @Valid LogRequest request
    ) throws JsonProcessingException {
    	ObjectMapper objectMapper = new ObjectMapper();
    	
    	// Recupera ou gera o Trace ID
        String traceId = request.traceId();
        
        System.out.println("MESSAGE: "+request.errorMessage());

        if (traceId == null || traceId.isBlank()) {
            traceId = UUID.randomUUID().toString();
        }

        // Converte LogRequest para JSON
        Map<String, Object> logData =
                objectMapper.convertValue(
                        request,
                        new com.fasterxml.jackson.core.type.TypeReference<
                                Map<String, Object>>() {}
                );

        // Atualiza o Trace ID no JSON
        logData.put("trace-id", traceId);

        String json = objectMapper.writeValueAsString(logData);
        
        System.out.println("TESTE 2 - Objeto original:");
        System.out.println(request.errorMessage());

        System.out.println("TESTE 3 - Após convertValue:");
        System.out.println(logData.get("error-message"));

        System.out.println("TESTE 4 - Após writeValueAsString:");
        System.out.println(json);

        // Registra conforme a severidade
        switch (request.severity()) {

            case "TRACE" -> log.trace(json);

            case "DEBUG" -> log.debug(json);

            case "INFO" -> log.info(json);

            case "WARN" -> log.warn(json);

            case "ERROR" -> log.error(json);

            default -> throw new IllegalArgumentException(
                    "Severity inválida: " + request.severity()
            );
        }

        // Retorna o Trace ID utilizado
        return Map.of("trace-id", traceId);
    }
    
}
