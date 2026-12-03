package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.dto.UserDto;
import com.ravishandev.epicreads.service.ProfileService;
import com.ravishandev.epicreads.util.AppUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/profiles")
public class ProfileController {

  @Path("/update-profile")
  @PUT
  @Produces(MediaType.APPLICATION_JSON)
  public Response updateUserProfile(String jsonData, @Context HttpServletRequest request) {
    UserDto userDto = AppUtil.GSON.fromJson(jsonData, UserDto.class);
    String response = new ProfileService().updateProfile(userDto, request);
    return Response.ok().entity(response).build();
  }

  @Path("/user-profile")
  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public Response fetchUserProfile(@Context HttpServletRequest request) {
    String response = new ProfileService().fetchUserProfile(request);
    return Response.ok().entity(response).build();
  }
}
