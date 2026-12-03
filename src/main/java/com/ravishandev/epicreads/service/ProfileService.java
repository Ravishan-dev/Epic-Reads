package com.ravishandev.epicreads.service;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.dto.UserDto;
import com.ravishandev.epicreads.entity.Address;
import com.ravishandev.epicreads.entity.City;
import com.ravishandev.epicreads.entity.User;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;
import com.ravishandev.epicreads.validation.Validator;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;

public class ProfileService {

  public String updateProfile(UserDto userDto, @Context HttpServletRequest request) {

    JsonObject responseObj = new JsonObject();
    String message = "";
    boolean status = false;

    if (userDto.getFirstName() == null) {
      message = "First name is Required";
    } else if (userDto.getFirstName().isBlank()) {
      message = "First name cannot be Empty";
    } else if (userDto.getLastName() == null) {
      message = "Last name is Required";
    } else if (userDto.getLastName().isBlank()) {
      message = "Last name cannot be Empty";
    } else if (userDto.getEmail() == null) {
      message = "Email Address is Required";
    } else if (userDto.getEmail().isBlank()) {
      message = "Email Address cannot be Empty";
    } else if (!userDto.getEmail().matches(Validator.EMAIL_VALIDATION)) {
      message = "Please provide a valid Email Address";
    } else if (userDto.getMobile() == null) {
      message = "Mobile number is Required";
    } else if (userDto.getMobile().isBlank()) {
      message = "Mobile number cannot be Empty";
    } else if (!userDto.getMobile().matches(Validator.MOBILE_VALIDATION)) {
      message = "Please provide a valid mobile number";
    } else if (userDto.getLineOne() == null) {
      message = "Address line one is Required";
    } else if (userDto.getLineOne().isBlank()) {
      message = "Address line one cannot be Empty";
    } else if (userDto.getCityId() <= 0) {
      message = "Please select your city";
    } else if (userDto.getPostalCode() == null) {
      message = "Postal Code is Required";
    } else if (userDto.getPostalCode().isBlank()) {
      message = "Postal Code cannot be empty";
    } else if (!userDto.getPostalCode().matches(Validator.POSTAL_CODE_VALIDATION)) {
      message = "Please provide a valid Postal Code";
    } else {

      HttpSession session = request == null ? null : request.getSession(false);
      User currentUser = session == null ? null : (User) session.getAttribute("user");
      Session hibernateSession = HibernateUtil.getSessionFactory().openSession();

      if (session == null || currentUser == null) {
        message = "Please Log into your account";
      }

      User dbUser = hibernateSession.createNamedQuery("User.getByEmail", User.class)
          .setParameter("email", currentUser.getEmail())
          .getSingleResultOrNull();

      Address userAddress = hibernateSession.createQuery("FROM Address a WHERE a.user=:user", Address.class)
          .setParameter("user", dbUser)
          .getSingleResultOrNull();

      City city = hibernateSession.createQuery("FROM City c WHERE c.id=:id", City.class)
          .setParameter("id", userDto.getCityId())
          .getSingleResultOrNull();

      if (dbUser != null) {
        dbUser.setFirstName(userDto.getFirstName());
        dbUser.setLastName(userDto.getLastName());
        dbUser.setEmail(userDto.getEmail());
        userAddress.setLineOne(userDto.getLineOne());
        userAddress.setLineTwo(userDto.getLineTwo());
        userAddress.setMobile(userDto.getMobile());
        userAddress.setPostalCode(userDto.getPostalCode());
        userAddress.setCity(city);
      }

      Transaction transaction = hibernateSession.beginTransaction();
      try {
        hibernateSession.merge(dbUser);
        hibernateSession.merge(userAddress);
        transaction.commit();
        currentUser.setFirstName(dbUser.getFirstName());
        currentUser.setLastName(dbUser.getLastName());
        currentUser.setEmail(dbUser.getEmail());
        message = "Profile Updated!";
        status = true;
      } catch (HibernateException e) {
        transaction.rollback();
        message = "Profile Udate Failed during the Process...Please try again : " + e.getMessage();
      }

      hibernateSession.close();
    }

    responseObj.addProperty("message", message);
    responseObj.addProperty("status", status);

    return AppUtil.GSON.toJson(responseObj);
  }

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
