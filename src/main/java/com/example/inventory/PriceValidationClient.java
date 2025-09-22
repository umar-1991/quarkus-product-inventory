package com.example.inventory;

import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "price-validation")
@Path("/validate")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface PriceValidationClient {

    @POST
    Uni<PriceValidationResponse> validate(PriceValidationRequest request);

    // NOTE: nested class inside the interface
    class PriceValidationRequest {
        public Long productId;
        public Double price;
        public String currency;

        public PriceValidationRequest() {}
        public PriceValidationRequest(Long productId, Double price, String currency) {
            this.productId = productId;
            this.price = price;
            this.currency = currency;
        }
    }
}
