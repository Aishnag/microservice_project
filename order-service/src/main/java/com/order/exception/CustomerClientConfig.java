package com.order.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Util;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerClientConfig {

    @Bean
    public ErrorDecoder errorDecoder() {

        return (methodKey, response) -> {
            String body = "";

            try {
                if (response.body() != null) {
                    body = Util.toString(response.body().asReader());
                }

                ObjectMapper mapper = new ObjectMapper();
                mapper.findAndRegisterModules();

                CustomProblemDetail error = null;

                // Parse JSON ONLY if body is present
                if (body != null && !body.isBlank()) {
                    try {
                        error = mapper.readValue(body, CustomProblemDetail.class);
                    } catch (Exception ignored) {
                        // body was not JSON — ignore parsing failure
                    }
                }

                // ---------- 404 HANDLING ----------
                if (response.status() == 404) {
                    return new CustomerNotFoundException(
                            error != null ? error.getDetail() : "Customer not found",
                            error != null ? error.getCustomerId() : null
                    );
                }

                // ---------- OTHER ERRORS ----------
                String message =
                        (error != null && error.getDetail() != null)
                                ? error.getDetail()
                                : "External service error";

                return new RuntimeException(message);

            } catch (Exception e) {
                return new RuntimeException("Error decoding error response", e);
            }
        };
    }

}
