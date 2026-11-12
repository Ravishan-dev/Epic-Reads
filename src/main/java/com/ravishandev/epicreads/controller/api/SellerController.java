package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.dto.SellerDto;
import com.ravishandev.epicreads.service.SellerService;
import com.ravishandev.epicreads.util.AppUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/seller")
public class SellerController {

  @Path("/dashboard")
  @GET
  public Response loadDashboard(@Context HttpServletRequest request) {
    String response = new SellerService().loadDashboard(request);
    return Response.ok().entity(response).build();
  }

  @Path("/login")
  @POST
  @Produces(MediaType.APPLICATION_JSON)
  public Response userLogin(String jsondata, @Context HttpServletRequest request) {
    SellerDto seller = AppUtil.GSON.fromJson(jsondata, SellerDto.class);
    String response = new SellerService().login(seller, request);
    return Response.ok().entity(response).build();
  }

  @Path("/sign-up")
  @POST
  @Produces(MediaType.APPLICATION_JSON)
  public Response signUp(String jsondata, @Context HttpServletRequest request) {
    SellerDto seller = AppUtil.GSON.fromJson(jsondata, SellerDto.class);
    String response = new SellerService().signUp(seller, request);
    return Response.ok().entity(response).build();
  }

}
