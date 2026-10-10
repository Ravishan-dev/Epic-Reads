package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.dto.UserDto;
import com.ravishandev.epicreads.service.UserService;
import com.ravishandev.epicreads.util.AppUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
public class UserController {

  @Path("/login")
  @POST
  @Produces(MediaType.APPLICATION_JSON)
  public Response login(String jsondata, @Context HttpServletRequest request) {
    UserDto userDto = AppUtil.GSON.fromJson(jsondata, UserDto.class);
    String responseJson = new UserService().login(userDto, request);
    return Response.ok().entity(responseJson).build();
  }

  @Path("/sign-up")
  @POST
  @Produces(MediaType.APPLICATION_JSON)
  public Response signIn(String jsondata, @Context HttpServletRequest request) {
    UserDto userDto = AppUtil.GSON.fromJson(jsondata, UserDto.class);
    String response = new UserService().signIn(userDto, request);
    return Response.ok().entity(response).build();
  }
}
