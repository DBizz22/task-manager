package com.dbizz.taskmanager.exception;

import com.dbizz.taskmanager.dto.ErrorResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class BadArgumentException implements ExceptionMapper<IllegalArgumentException> {
    @Override
    public Response toResponse(IllegalArgumentException exception) {
        ErrorResponse error = new ErrorResponse("Bad Argument",
                exception.getMessage()!=null? exception.getMessage() : "Unexpected Error",
                400);
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(error)
                .build();
    }
}
