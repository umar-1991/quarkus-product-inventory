package com.example.inventory;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectMock;
import io.restassured.http.ContentType;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class ProductResourceTest {

    @Inject
    ProductRepository repo;

    @InjectMock
    @RestClient
    PriceValidationClient priceClient;

    @BeforeEach
    void setup() {
        Mockito.when(priceClient.validate(Mockito.any()))
               .thenReturn(Uni.createFrom().item(new PriceValidationResponse(true, "ok", null)));
    }

    @Test
    void create_and_get_product() {
        String body = """
            { "name":"Mouse", "description":"Wireless", "stock":10, "price":799.0, "currency":"INR" }
            """;

        Long id =
        given().contentType(ContentType.JSON)
               .body(body)
        .when().post("/api/products")
        .then().statusCode(201)
               .body("id", notNullValue())
               .extract().jsonPath().getLong("id");

        given().when().get("/api/products/{id}", id)
               .then().statusCode(200)
               .body("id", equalTo(id.intValue()))
               .body("name", equalTo("Mouse"));
    }
}
