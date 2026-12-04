package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.service.BookService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/books")
public class BookController {

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public Response loadCategories(@Context HttpServletRequest request) {
    String response = new BookService().loadCategories(request);
    return Response.ok().entity(response).build();
  }
}
