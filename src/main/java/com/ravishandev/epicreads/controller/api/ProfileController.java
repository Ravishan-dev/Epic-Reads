package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.service.ProfileService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/profiles")
public class ProfileController {

  @Path("/user-profile")
  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public Response fetchUserProfile(@Context HttpServletRequest request) {
    String response = new ProfileService().fetchUserProfile(request);
    return Response.ok().entity(response).build();
  }
}
