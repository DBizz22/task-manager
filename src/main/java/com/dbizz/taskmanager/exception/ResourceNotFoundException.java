package com.dbizz.taskmanager.exception;

import com.dbizz.taskmanager.dto.ErrorResponse;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ResourceNotFoundException implements ExceptionMapper<NotFoundException> {

    @Override
    public Response toResponse(NotFoundException exception) {
        ErrorResponse error = new ErrorResponse("Not Found",
                exception.getMessage()!=null? exception.getMessage() : "Unexpected Error",
                404);

        return Response.status(Response.Status.NOT_FOUND)
                .entity(error)
                .build();
    }
}
