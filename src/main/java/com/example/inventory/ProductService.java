package com.example.inventory;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import com.example.inventory.WebAppExceptionMapper;

@ApplicationScoped
public class ProductService {

    @Inject ProductRepository repo;

    @Inject
    @RestClient
    PriceValidationClient priceClient;

    public Uni<Product> createWithPriceValidation(Product p) {
        return repo.create(p)
            .flatMap(saved ->
                priceClient.validate(new PriceValidationClient.PriceValidationRequest(
                        saved.getId(), saved.getPrice(), saved.getCurrency()))
                    .onFailure().recoverWithItem(new PriceValidationResponse(true, "service down - allowed", null))
                    .flatMap(resp -> {
                        if (!resp.valid) {
                            return repo.delete(saved.getId())
                                .replaceWith(() -> { throw new WebAppException("INVALID_PRICE: " + resp.reason, 422); });
                        }
                        if (resp.recommendedPrice != null) {
                            saved.setPrice(resp.recommendedPrice);
                        }
                        return Uni.createFrom().item(saved);
                    })
            ); // <— this single closing parenthesis+semicolon ends the outer flatMap
    }


    public Uni<Boolean> updateWithPriceValidation(Long id, Product p) {
        return repo.findById(id).flatMap(existing -> {
            if (existing == null) return Uni.createFrom().item(false);

            Double newPrice = (p.getPrice() != null) ? p.getPrice() : existing.getPrice();
            String newCurrency = (p.getCurrency() != null) ? p.getCurrency() : existing.getCurrency();

            return priceClient.validate(new PriceValidationClient.PriceValidationRequest(id, newPrice, newCurrency))
                .onFailure().recoverWithItem(new PriceValidationResponse(true, "service down - allowed", null))
                .flatMap(resp -> {
                    if (!resp.valid) return Uni.createFrom().item(false);
                    if (resp.recommendedPrice != null && p.getPrice() == null) {
                        p.setPrice(resp.recommendedPrice);
                    }
                    return repo.update(id, p);
                });
        });
    }
    
    public static class WebAppException extends RuntimeException {
        public final int status;
        public WebAppException(String message, int status) {
            super(message);
            this.status = status;
        }
    }
}
