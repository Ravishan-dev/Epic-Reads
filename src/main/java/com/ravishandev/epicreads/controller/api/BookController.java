package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.service.BookService;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/books")
public class BookController {

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public Response loadCategories() {
    String response = new BookService().loadCategories();
    return Response.ok().entity(response).build();
  }
}
