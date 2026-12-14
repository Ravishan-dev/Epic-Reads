package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.dto.BookDto;
import com.ravishandev.epicreads.service.BookService;
import com.ravishandev.epicreads.util.AppUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/books")
public class BookController {

  @Path("/save-book")
  @POST
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public Response saveBook(String jsondata, @Context HttpServletRequest request) {
    BookDto bookDto = AppUtil.GSON.fromJson(jsondata, BookDto.class);
    String response = new BookService().saveBook(bookDto, request);
    return Response.ok().entity(response).build();
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public Response loadCategories(@Context HttpServletRequest request) {
    String response = new BookService().loadCategories(request);
    return Response.ok().entity(response).build();
  }
}
