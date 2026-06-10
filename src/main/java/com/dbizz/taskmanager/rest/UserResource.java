package com.dbizz.taskmanager.rest;

import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.dto.UserDTO;
import com.dbizz.taskmanager.service.UserService;
import com.dbizz.taskmanager.util.IDValidator;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/users")
public class UserResource {

    @Inject
    private UserService userService;

    @GET
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getAllUsers(){
        List<UserDTO> users= userService.getAllUsers();
        return Response.status(Response.Status.OK)
                .entity(users)
                .build();
    }

    @GET
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getUser(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        UserDTO user =  userService.getUser(id);
        return Response.status(Response.Status.OK)
                .entity(user)
                .build();
    }

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response createUser(@Valid UserDTO userDTO){
        UserDTO user = userService.createUser(userDTO);
        return Response.status(Response.Status.CREATED)
                .entity(user)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response updateUser(@PathParam("id") @Positive(message = "Invalid ID") Long id,
                               @Valid UserDTO userDTO){
        UserDTO user = userService.updateUser(id, userDTO);
        return Response.status(Response.Status.OK)
                .entity(user)
                .build();
    }

    @GET
    @Path("/{id}/tasks")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getUsersTasks(@PathParam("id") @Positive(message = "Invalid ID")  Long id){
        List<TaskDTO> tasks = userService.getUserTasks(id);
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }
}
