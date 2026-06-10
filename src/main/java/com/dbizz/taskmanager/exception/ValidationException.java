package com.dbizz.taskmanager.exception;

import com.dbizz.taskmanager.dto.ErrorResponse;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.validation.ConstraintViolationException;

@Provider
public class ValidationException implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        ErrorResponse error = new ErrorResponse("Validation Error",
                exception.getMessage()!=null?exception.getMessage():"Unexpected Error",
                400);

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(error)
                .build();
    }
}
