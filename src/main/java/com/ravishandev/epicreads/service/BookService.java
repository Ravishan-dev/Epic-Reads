package com.ravishandev.epicreads.service;

import java.util.List;

import org.hibernate.Session;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.entity.Category;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;

public class BookService {

  public String loadCategories() {

    JsonObject responseObj = new JsonObject();
    Session hibernateSession = HibernateUtil.getSessionFactory().openSession();

    List<Category> categoryList = hibernateSession.createQuery("FROM Category c", Category.class)
        .getResultList();

    responseObj.add("categories", AppUtil.GSON.toJsonTree(categoryList));

    return AppUtil.GSON.toJson(responseObj);
  }
}
