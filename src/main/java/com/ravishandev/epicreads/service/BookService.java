package com.ravishandev.epicreads.service;

import java.util.List;

import org.hibernate.Session;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.entity.Category;
import com.ravishandev.epicreads.entity.Seller;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;

public class BookService {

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
