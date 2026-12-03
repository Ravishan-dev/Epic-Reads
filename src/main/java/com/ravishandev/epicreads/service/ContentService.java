package com.ravishandev.epicreads.service;

import java.util.List;

import org.hibernate.Session;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.entity.City;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;

public class ContentService {

  public String loadCities() {

    JsonObject responseObj = new JsonObject();

    Session hibernateSession = HibernateUtil.getSessionFactory().openSession();
    List<City> cityList = hibernateSession.createQuery("FROM City c", City.class).getResultList();
    responseObj.add("cities", AppUtil.GSON.toJsonTree(cityList));

    hibernateSession.close();

    return AppUtil.GSON.toJson(responseObj);

  }
}
