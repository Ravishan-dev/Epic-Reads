package com.ravishandev.epicreads.controller.api;

import com.ravishandev.epicreads.dto.BookDto;
import com.ravishandev.epicreads.service.BookService;
import com.ravishandev.epicreads.util.AppUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/books")
public class BookController {

  @Path("add-book")
  @Produces(MediaType.APPLICATION_JSON)
  @POST
  public Response addBook(String jsondata, @Context HttpServletRequest request) {
    BookDto bookDto = AppUtil.GSON.fromJson(jsondata, BookDto.class);
    String response = new BookService().addBook(bookDto, request);
    return Response.ok().entity(response).build();
  }

  @Path("/load-categories")
  @GET
  public Response loadCategories(String jsondata) {
    String categories = new BookService().loadCategories();
    return Response.ok().entity(categories).build();
  }
}
