package com.example.inventory;

import com.example.inventory.ProductService.WebAppException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class WebAppExceptionMapper implements ExceptionMapper<WebAppException> {
    @Override
    public Response toResponse(WebAppException e) {
        return Response.status(e.status).entity(new ErrorPayload(e.getMessage())).build();
    }
    public static class ErrorPayload {
        public String error;
        public ErrorPayload() {}
        public ErrorPayload(String error) { this.error = error; }
    }
}
