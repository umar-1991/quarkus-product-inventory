package com.example.inventory;

import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;        // IMPORTANT: do NOT import java.nio.file.Path
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject ProductRepository repo;
    @Inject ProductService service;

    @POST
    public Uni<Response> create(@Valid Product p) {
        return service.createWithPriceValidation(p)
                .onItem().transform(saved -> Response.status(Response.Status.CREATED).entity(saved).build());
    }

    @GET
    public Multi<Product> list() {
        return repo.listAll();
    }

    @GET
    @Path("/{id}")
    public Uni<Response> get(@PathParam("id") Long id) {
        return repo.findById(id)
            .onItem().transform(p -> p == null
                ? Response.status(Response.Status.NOT_FOUND).build()
                : Response.ok(p).build());
    }

    @PUT
    @Path("/{id}")
    public Uni<Response> update(@PathParam("id") Long id, Product incoming) {
        return service.updateWithPriceValidation(id, incoming)
            .onItem().transform(updated -> {
            	if (!updated) {
            	    return Response.status(422)
            	                   .entity(new WebAppExceptionMapper.ErrorPayload("Update rejected or product not found"))
            	                   .build();
            	}
                return Response.noContent().build();
            });
    }

    @DELETE
    @Path("/{id}")
    public Uni<Response> delete(@PathParam("id") Long id) {
        return repo.delete(id)
            .onItem().transform(deleted -> deleted
                ? Response.noContent().build()
                : Response.status(Response.Status.NOT_FOUND).build());
    }
}
