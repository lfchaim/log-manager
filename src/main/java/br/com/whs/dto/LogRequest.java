package br.com.whs.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record LogRequest(

    @NotBlank
    @JsonProperty("schema-version")
    String schemaVersion,

    @NotBlank
    String domain,

    @NotBlank
    String source,

    @NotBlank
    String destination,

    @NotBlank
    @Pattern(
        regexp = "TRACE|DEBUG|INFO|WARN|ERROR",
        message = "severity deve ser TRACE, DEBUG, INFO, WARN ou ERROR"
    )
    String severity,

    @NotBlank
    String criticality,

    @NotBlank
    String timestamp,

    @NotNull
    @PositiveOrZero
    @JsonProperty("duration-ms")
    Long durationMs,

    @NotBlank
    @JsonProperty("trace-id")
    String traceId,

    @NotBlank
    @JsonProperty("error-code")
    String errorCode,

    @NotBlank
    @JsonProperty("error-message")
    String errorMessage,

    @Valid
    @NotNull
    @JsonProperty("error-detail")
    ErrorDetail errorDetail,

    @NotBlank
    String service,

    @NotBlank
    String environment

) {

    public record ErrorDetail(

        String operation,

        String component,

        String stage,

        @JsonProperty("document-type")
        String documentType,

        @JsonProperty("document-reference")
        String documentReference,

        @JsonProperty("sap-message-class")
        String sapMessageClass,

        @JsonProperty("sap-message-number")
        String sapMessageNumber,

        String dependency,

        @JsonProperty("http-status")
        Integer httpStatus,

        Boolean retryable,

        Integer attempt,

        @JsonProperty("sensitive-data-included")
        Boolean sensitiveDataIncluded

    ) {}
}
