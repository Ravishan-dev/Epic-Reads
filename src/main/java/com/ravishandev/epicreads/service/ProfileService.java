package com.ravishandev.epicreads.service;

import org.hibernate.Session;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.dto.UserDto;
import com.ravishandev.epicreads.entity.Address;
import com.ravishandev.epicreads.entity.User;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;

public class ProfileService {

  public String fetchUserProfile(@Context HttpServletRequest request) {

    JsonObject responseObj = new JsonObject();

    HttpSession session = request == null ? null : request.getSession(false);
    User user = session == null ? null : (User) session.getAttribute("user");

    Session hibernateSession = HibernateUtil.getSessionFactory().openSession();

    if (user != null) {

      UserDto userDto = new UserDto();
      userDto.setId(user.getId());
      userDto.setFirstName(user.getFirstName());
      userDto.setLastName(user.getLastName());
      userDto.setEmail(user.getEmail());

      Address address = hibernateSession.createQuery("FROM Address a WHERE a.user=:user", Address.class)
          .setParameter("user", user).getSingleResultOrNull();

      if (address != null) {
        userDto.setLineOne(address.getLineOne());
        userDto.setLineTwo(address.getLineTwo());
        userDto.setMobile(address.getMobile());
        userDto.setPostalCode(address.getPostalCode());
        userDto.setCityId(address.getCity().getId());
        userDto.setCityName(address.getCity().getName());
      }

      responseObj.add("user", AppUtil.GSON.toJsonTree(userDto));

    }

    hibernateSession.close();
    return AppUtil.GSON.toJson(responseObj);
  }
}
