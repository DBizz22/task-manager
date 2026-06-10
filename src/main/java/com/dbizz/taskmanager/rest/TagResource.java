package com.dbizz.taskmanager.rest;

import com.dbizz.taskmanager.dto.TagDTO;
import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.repo.TagRepo;
import com.dbizz.taskmanager.service.TagService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/tags")
public class TagResource {

    @Inject
    private TagService tagService;

    @GET
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTags(){
        List<TagDTO> tags = tagService.getAllTags();
        return Response.status(Response.Status.OK)
                .entity(tags)
                .build();
    }

    @GET
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTagById(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        TagDTO tag = tagService.getByTagId(id);
        return Response.status(Response.Status.OK)
                .entity(tag)
                .build();
    }

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response createTag(@Valid TagDTO tagDTO){
        TagDTO tag = tagService.createTag(tagDTO);
        return Response.status(Response.Status.CREATED)
                .entity(tag)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response updateTag(@PathParam("id") @Positive(message = "Invalid ID") Long id,
                              @Valid TagDTO tagDTO){
        TagDTO tag = tagService.updateTag(id,tagDTO);
        return Response.status(Response.Status.OK)
                .entity(tag)
                .build();
    }

    @DELETE
    @Path("/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response deleteTag(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        tagService.deleteTag(id);
        return Response.status(Response.Status.NO_CONTENT)
                .build();
    }

    @GET
    @Path("/search")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTagByKeyword(@QueryParam("q") @NotBlank(message = "Empty keyword") String keyword){
        TagDTO tag = tagService.searchTags(keyword);
        return Response.status(Response.Status.OK)
                .entity(tag)
                .build();
    }

    @GET
    @Path("/popular")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getPopularTag(@QueryParam("limit") @DefaultValue("10") @Positive(message = "Non positive Integer") Integer limit){
        List<TagDTO> tags = tagService.getPopularTags(limit);
        return Response.status(Response.Status.OK)
                .entity(tags)
                .build();
    }

    @GET
    @Path("/{id}/tasks")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response getTasks(@PathParam("id") @Positive(message = "Invalid ID") Long id){
        List<TaskDTO> tasks = tagService.getTasksByTag(id);
        return Response.status(Response.Status.OK)
                .entity(tasks)
                .build();
    }
}
