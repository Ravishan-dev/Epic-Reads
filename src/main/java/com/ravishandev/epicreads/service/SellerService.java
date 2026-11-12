package com.ravishandev.epicreads.service;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.dto.SellerDto;
import com.ravishandev.epicreads.entity.Role;
import com.ravishandev.epicreads.entity.Seller;
import com.ravishandev.epicreads.entity.Status;
import com.ravishandev.epicreads.entity.User;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;
import com.ravishandev.epicreads.validation.Validator;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;

public class SellerService {

  public String loadDashboard(@Context HttpServletRequest request) {
    JsonObject resObj = new JsonObject();
    String message = "";
    boolean status = false;

    HttpSession session = request == null ? null : request.getSession(false);

    if (session == null) {
      message = "Please Log in into you're Seller Account";
    } else {
      Seller seller = (Seller) session.getAttribute("seller");
      if (seller == null) {
        message = "Please Log into you're Seller Account";
      } else {
        status = true;
      }
    }

    resObj.addProperty("status", status);
    resObj.addProperty("message", message);
    return AppUtil.GSON.toJson(resObj);

  }

  public String login(SellerDto sellerDto, @Context HttpServletRequest request) {
    JsonObject rObject = new JsonObject();
    String message = "";
    boolean status = false;

    if (sellerDto.getCompanyEmail() == null) {
      message = "Email Address is Required";
    } else if (sellerDto.getCompanyEmail().isBlank()) {
      message = "Email Address cannot be Empty";
    } else if (!sellerDto.getCompanyEmail().matches(Validator.EMAIL_VALIDATION)) {
      message = "Please provide a valid Email Address";
    } else if (sellerDto.getPassword() == null) {
      message = "Password is Required";
    } else if (sellerDto.getPassword().isBlank()) {
      message = "Password cannot be Empty";
    } else if (!sellerDto.getPassword().matches(Validator.PASSWORD_VALIDATION)) {
      message = "Please provide a valid Password \n" +
          "The password must be at least 8 characters long and include at least one uppercase letter, " +
          "one lowercase letter, one digit, and one special character";
    } else {
      Session hibernateSession = HibernateUtil.getSessionFactory().openSession();
      Seller seller = hibernateSession.createQuery("FROM Seller s WHERE s.companyEmail=:email", Seller.class)
          .setParameter("email", sellerDto.getCompanyEmail())
          .getSingleResultOrNull();

      if (seller == null) {
        message = "Account Not Found Please Register First";
      } else {
        if (!seller.getPassword().equals(sellerDto.getPassword())) {
          message = "Invalid Credentials Please try again.";
        } else {
          HttpSession session = request == null ? null : request.getSession(false);
          if (session == null) {
            message = "Please login into you're user acoount First";
          } else {
            Transaction transaction = hibernateSession.beginTransaction();

            try {
              hibernateSession.persist(seller);
              transaction.commit();
              session.setAttribute("seller", seller);
              message = "Account Created";
              status = true;
            } catch (HibernateException e) {
              transaction.rollback();
              message = "Account Creation Failed" + e.getMessage();
            }
          }
        }
      }

      hibernateSession.close();
    }

    rObject.addProperty("message", message);
    rObject.addProperty("status", status);
    return AppUtil.GSON.toJson(rObject);
  }

  public String signUp(SellerDto sellerDto, @Context HttpServletRequest request) {

    JsonObject resObj = new JsonObject();
    String message = "";
    boolean status = false;

    if (sellerDto == null) {
      message = "Seller details are Required";
    } else if (sellerDto.getCompanyName() == null) {
      message = "Company Name is Required";
    } else if (sellerDto.getCompanyName().isBlank()) {
      message = "Company name cannot be Empty";
    } else if (sellerDto.getCompanyEmail() == null) {
      message = "Company Email is Required";
    } else if (sellerDto.getCompanyEmail().isBlank()) {
      message = "Company Email is Required";
    } else if (!sellerDto.getCompanyEmail().matches(Validator.EMAIL_VALIDATION)) {
      message = "Please provide a valid Email Address";
    } else if (sellerDto.getCompanyMobile() == null) {
      message = "Mobile Number is Required";
    } else if (sellerDto.getCompanyMobile().isBlank()) {
      message = "Mobile Number cannot be Empty";
    } else if (!sellerDto.getCompanyMobile().matches(Validator.MOBILE_VALIDATION)) {
      message = "Please Provide a valid Mobile Number";
    } else if (sellerDto.getPassword() == null) {
      message = "Password is Required";
    } else if (sellerDto.getPassword().isBlank()) {
      message = "Password cannot be Empty";
    } else if (!sellerDto.getPassword().matches(Validator.PASSWORD_VALIDATION)) {
      message = "Please provide a valid password \n" +
          "The password must be at least 8 characters long and include at least one uppercase letter, " +
          "one lowercase letter, one digit, and one special character";
    } else if (sellerDto.getConfirm() == null) {
      message = "Confirm Password is Required";
    } else if (sellerDto.getConfirm().isBlank()) {
      message = "Confirm Password cannot be Empty";
    } else if (!sellerDto.getPassword().equals(sellerDto.getConfirm())) {
      message = "Password does not match";
    } else {
      HttpSession session = request == null ? null : request.getSession(false);
      User currentUser = session == null ? null : (User) session.getAttribute("user");

      if (currentUser == null) {
        message = "Please Login or Register as a User First";
      } else {
        Session hibernateSession = HibernateUtil.getSessionFactory().openSession();
        currentUser = hibernateSession.get(User.class, currentUser.getId());

        Seller seller = hibernateSession.createQuery("FROM Seller s WHERE s.companyEmail=:email", Seller.class)
            .setParameter("email", sellerDto.getCompanyEmail())
            .getSingleResultOrNull();

        if (seller != null) {
          message = "This Email Already Exists Please Login";
        } else {
          Seller s = new Seller();
          s.setCompanyName(sellerDto.getCompanyName());
          s.setCompanyEmail(sellerDto.getCompanyEmail());
          s.setCompanyMobile(sellerDto.getCompanyMobile());
          s.setPassword(sellerDto.getPassword());

          Status verifiedStatus = hibernateSession.createNamedQuery("Status.findByValue", Status.class)
              .setParameter("value", String.valueOf(Status.type.VERIFIED))
              .getSingleResultOrNull();

          Role role = hibernateSession.createQuery("FROM Role r WHERE r.value=:value", Role.class)
              .setParameter("value", String.valueOf(Role.role.SELLER))
              .getSingleResultOrNull();

          if (currentUser == null || currentUser.getStatus() == null
              || !String.valueOf(Status.type.VERIFIED).equals(currentUser.getStatus().getValue())) {
            message = "Please Verify Your User Account before sign up";
          } else {
            s.setUser(currentUser);
            s.setStatus(verifiedStatus);
            s.setRole(role);

            Transaction transaction = hibernateSession.beginTransaction();
            try {
              hibernateSession.persist(s);
              transaction.commit();
              message = "Account Created";
              status = true;
            } catch (HibernateException e) {
              transaction.rollback();
              message = "Account Creation Failed Please try again" + e.getMessage();
            }
          }
        }

        hibernateSession.close();
      }
    }
    resObj.addProperty("message", message);
    resObj.addProperty("status", status);
    return AppUtil.GSON.toJson(resObj);
  }
}
