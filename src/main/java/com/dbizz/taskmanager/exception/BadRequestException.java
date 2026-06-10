package com.dbizz.taskmanager.exception;

import com.dbizz.taskmanager.dto.ErrorResponse;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class BadRequestException implements ExceptionMapper<jakarta.ws.rs.BadRequestException> {

    @Override
    public Response toResponse(jakarta.ws.rs.BadRequestException exception) {
        ErrorResponse error = new ErrorResponse("Bad Request",
                exception.getMessage()!=null? exception.getMessage() : "Unexpected Error",
                400);

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(error)
                .build();
    }
}
