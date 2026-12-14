package com.ravishandev.epicreads.service;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.dto.BookDto;
import com.ravishandev.epicreads.entity.Book;
import com.ravishandev.epicreads.entity.Category;
import com.ravishandev.epicreads.entity.Seller;
import com.ravishandev.epicreads.entity.User;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;
import com.ravishandev.epicreads.entity.Status;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;

public class BookService {

  public String saveBook(BookDto bookDto, @Context HttpServletRequest request) {
    JsonObject responseObj = new JsonObject();
    String message = "";
    boolean status = false;

    if (bookDto.getTittle() == null) {
      message = "Title is Required";
    } else if (bookDto.getTittle().isBlank()) {
      message = "Title cannot be Empty";
    } else if (bookDto.getAuthor() == null) {
      message = "Author is Required";
    } else if (bookDto.getAuthor().isBlank()) {
      message = "Author cannot be Empty";
    } else if (bookDto.getIsbn() == null) {
      message = "ISBN is Required";
    } else if (bookDto.getIsbn().isBlank()) {
      message = "ISBN cannot be Empty";
    } else if (bookDto.getDesciption() == null) {
      message = "Description is Required";
    } else if (bookDto.getDesciption().isBlank()) {
      message = "Description cannot be Empty";
    } else if (bookDto.getPrice() == null) {
      message = "Price is Required";
    } else if (bookDto.getPrice().isBlank()) {
      message = "Price cannot be Empty";
    } else if (bookDto.getQty() == null) {
      message = "Quiantity is Required";
    } else if (bookDto.getQty().isBlank()) {
      message = "Quiantity cannot be Empty";
    } else if (bookDto.getCategoryId() == 0) {
      message = "Please select a Category";
    } else {

      HttpSession session = request == null ? null : request.getSession(false);
      User user = session == null ? null : (User) session.getAttribute("user");

      Session hibernateSession = HibernateUtil.getSessionFactory().openSession();

      if (session == null || user == null) {
        message = "Please Log Into your user account";
      } else {
        Seller seller = hibernateSession.createQuery("FROM Seller s WHERE s.user=:user", Seller.class)
            .setParameter("user", user)
            .getSingleResultOrNull();

        Category category = hibernateSession.createQuery("FROM Category c WHERE c.value=:value", Category.class)
            .setParameter("value", bookDto.getCategoryId())
            .getSingleResultOrNull();

        if (seller == null) {
          message = "The requested profile is not a seller account. Please register first as a seller or Log into your seller account";
        } else {
          Book book = new Book();
          book.setTittle(bookDto.getTittle());
          book.setAuthor(bookDto.getAuthor());
          book.setIsbn(bookDto.getIsbn());
          book.setPrice(bookDto.getPrice());
          book.setDescription(bookDto.getDesciption());
          book.setCategory(category);
          book.setQty(bookDto.getQty());
          book.setSeller(seller);

          Status status2 = hibernateSession
              .createNamedQuery("Status.findByValue", Status.class)
              .setParameter("value", String.valueOf(Status.type.ACTIVE))
              .getSingleResultOrNull();

          book.setStatus(status2);

          Transaction transaction = hibernateSession.beginTransaction();
          try {
            hibernateSession.persist(book);
            transaction.commit();
            message = "Product published. View it in your store.";
            status = true;
          } catch (HibernateException e) {
            transaction.rollback();
            message = "Unable to save the [object name] right now. Please try again later.";
          }
        }
      }

      hibernateSession.close();

    }

    responseObj.addProperty("message", message);
    responseObj.addProperty("status", status);

    return AppUtil.GSON.toJson(responseObj);
  }

  public String loadCategories(@Context HttpServletRequest request) {

    JsonObject responseObj = new JsonObject();
    HttpSession session = request == null ? null : request.getSession(false);
    Seller seller = session == null ? null : (Seller) session.getAttribute("seller");

    if (session != null && seller != null) {

      Session hibernateSession = HibernateUtil.getSessionFactory().openSession();

      List<Category> categoryList = hibernateSession.createQuery("FROM Category c", Category.class)
          .getResultList();

      responseObj.add("categories", AppUtil.GSON.toJsonTree(categoryList));

      hibernateSession.close();
    }
    return AppUtil.GSON.toJson(responseObj);
  }
}
