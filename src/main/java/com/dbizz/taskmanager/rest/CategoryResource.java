package com.dbizz.taskmanager.rest;

import com.dbizz.taskmanager.dto.CategoryDTO;
import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.service.CategoryService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/categories")
public class CategoryResource {

    @Inject
    private CategoryService categoryService;

    @GET
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getAllCategories(){
        List<CategoryDTO> categories = categoryService.getAllCategories();
        return Response.status(Response.Status.OK)
                .entity(categories)
                .build();
    }

    @Path("/{id}")
    @GET
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getCategory(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        CategoryDTO category = categoryService.getCategory(id);
        return Response.status(Response.Status.OK)
                .entity(category)
                .build();
    }

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response createCategory(@Valid CategoryDTO categoryDTO){
        CategoryDTO category = categoryService.createCategory(categoryDTO);
        return Response.status(Response.Status.OK)
                .entity(category)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response updateCategory(@PathParam("id") @Positive(message = "Invalid ID") Long id,
                                   @Valid CategoryDTO categoryDTO){
        CategoryDTO category = categoryService.updateCategory(id,categoryDTO);
        return Response.status(Response.Status.OK)
                .entity(category)
                .build();
    }

    @DELETE
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response deleteCategory(@PathParam("id")@Positive(message = "Invalid ID")  Long id){
        categoryService.deleteCategory(id);
        return Response.status(Response.Status.NO_CONTENT)
                .build();
    }

    @GET
    @Path("/{id}/tasks")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getCategoryTasks(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        List<TaskDTO> tasks = categoryService.getCategoryWithTasks(id);
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }
}
