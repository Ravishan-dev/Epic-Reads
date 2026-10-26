package com.ravishandev.epicreads.service;

import com.ravishandev.epicreads.dto.BookDto;
import com.ravishandev.epicreads.entity.Book;
import com.ravishandev.epicreads.entity.Category;
import com.ravishandev.epicreads.entity.Seller;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;

public class BookService {

  public String addBook(BookDto bookDto, @Context HttpServletRequest request) {
    JsonObject resObj = new JsonObject();
    String message = "";
    boolean status = false;

    if (bookDto.getTittle() == null) {
      message = "Tittle is Required";
    } else if (bookDto.getTittle().isBlank()) {
      message = "Tittle cannot be Empty";
    } else if (bookDto.getIsbn() == null) {
      message = "ISBN is Required";
    } else if (bookDto.getIsbn().isBlank()) {
      message = "ISBN cannot be Empty";
    } else if (bookDto.getDesciption() == null) {
      message = "Descrption is Required";
    } else if (bookDto.getDesciption().isBlank()) {
      message = "Descrption cannot be Empty";
    } else if (bookDto.getAuthor() == null) {
      message = "Author is Required";
    } else if (bookDto.getAuthor().isBlank()) {
      message = "Author cannot be Empty";
    } else if (bookDto.getQty() == null) {
      message = "Quatity is Requred";
    } else if (bookDto.getQty().isBlank()) {
      message = "Quatity cannot be Empty";
    } else if (bookDto.getCategoryId() == 0) {
      message = "Please Select a Category";
      message = String.valueOf(bookDto.getCategoryId());
    } else if (bookDto.getPrice() == null) {
      message = "Price Is Requred";
    } else if (bookDto.getPrice().isBlank()) {
      message = "Price cannot be Empty";
    } else {
      Session hibernateSession = HibernateUtil.getSessionFactory().openSession();
      HttpSession session = request == null ? null : request.getSession(false);
      Seller seller = session == null ? null : (Seller) session.getAttribute("seller");

      if (session == null || seller == null) {
        message = "Please Login into your seller account first";
      } else {
        Book book = new Book();
        book.setTittle(bookDto.getTittle());
        book.setIsbn(bookDto.getIsbn());
        book.setDescription(bookDto.getDesciption());
        book.setAuthor(bookDto.getAuthor());
        book.setQty(bookDto.getQty());

        Category category = hibernateSession.createQuery("FROM Category c WHERE c.value=:value", Category.class)
            .setParameter("value", bookDto.getCategoryId())
            .getSingleResultOrNull();

        com.ravishandev.epicreads.entity.Status status2 = hibernateSession
            .createNamedQuery("Status.findByValue", com.ravishandev.epicreads.entity.Status.class)
            .setParameter("value", String.valueOf(com.ravishandev.epicreads.entity.Status.type.ACTIVE))
            .getSingleResultOrNull();

        book.setCategory(category);
        book.setPrice(bookDto.getPrice());
        book.setSeller(seller);
        book.setStatus(status2);

        Transaction transaction = hibernateSession.beginTransaction();
        try {
          hibernateSession.persist(book);
          transaction.commit();
          message = "Entry Success";
          status = true;
        } catch (HibernateException e) {
          transaction.rollback();
          message = "Entry Failed Please Try Again!" + e.getMessage();
        }
      }

      hibernateSession.close();
    }

    resObj.addProperty("message", message);
    resObj.addProperty("status", status);
    return AppUtil.GSON.toJson(resObj);
  }

  public String loadCategories() {

    JsonObject resObj = new JsonObject();
    Session hibernateSession = HibernateUtil.getSessionFactory().openSession();
    List<Category> categories = hibernateSession.createQuery("FROM Category c", Category.class)
        .getResultList();

    resObj.add("categories", AppUtil.GSON.toJsonTree(categories));

    hibernateSession.close();
    return AppUtil.GSON.toJson(resObj);
  }

}
