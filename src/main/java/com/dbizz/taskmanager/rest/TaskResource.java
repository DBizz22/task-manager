package com.dbizz.taskmanager.rest;

import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.entity.Priority;
import com.dbizz.taskmanager.entity.Status;
import com.dbizz.taskmanager.service.TaskService;
import com.dbizz.taskmanager.util.StringValidator;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/tasks")
public class TaskResource {

    @Inject
    private TaskService taskService;

    @GET
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response getAllTasks(){
        List<TaskDTO> tasks = taskService.getAllTasks();
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }

    @GET
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTask(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        TaskDTO task = taskService.getTaskById(id);
        return Response.status(Response.Status.OK)
                .entity(task)
                .build();
    }

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response createTask(@Valid TaskDTO taskDTO) throws Exception {
        TaskDTO task = taskService.create(taskDTO);
        return Response.status(Response.Status.CREATED)
                .entity(task)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response updateTask(@PathParam("id") @Positive(message = "Invalid ID") Long id,
                               @Valid TaskDTO taskDTO) throws Exception {
        TaskDTO task =taskService.updateTask(id, taskDTO);
        return Response.status(Response.Status.OK)
                .entity(task)
                .build();
    }

    @DELETE
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response deleteTask(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        taskService.deleteTask(id);
        return getAllTasks();
//        return Response.status(Response.Status.NO_CONTENT)
//                .build();
    }

    @GET
    @Path("/status/{status}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTasksByStatus(@PathParam("status") @Pattern(regexp = StringValidator.StatusRegex, message = "Invalid Status") String statusStr){
        Status status = Status.fromString(statusStr);
        List<TaskDTO> tasks = taskService.getTaskByStatus(status);
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }

    @GET
    @Path("/priority/{priority}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTasksByPriority(@PathParam("priority") @Pattern(regexp = StringValidator.PriorityRegex, message = "Invalid Priority") String priorityStr){
        Priority priority = Priority.fromString(priorityStr);
        List<TaskDTO> tasks = taskService.getTaskByPriority(priority);
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }

    @GET
    @Path("/overdue")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getOverdueTasks(){
        List<TaskDTO> tasks = taskService.getOverdueTasks();
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }

    @PATCH
    @Path("/{id}/complete")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response markTaskAsCompleted(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        TaskDTO task = taskService.markAsCompleted(id);
        return Response.status(Response.Status.OK)
                .entity(task)
                .build();
    }

    @GET
    @Path("/search")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTaskByKeyword(@QueryParam("q") @NotBlank(message = "Empty Keyword") String keyword){
        List<TaskDTO> tasks = taskService.getTasksByTitle(keyword);
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }
}