package com.ravishandev.epicreads.service;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.JsonObject;
import com.ravishandev.epicreads.dto.UserDto;
import com.ravishandev.epicreads.entity.Role;
import com.ravishandev.epicreads.entity.Status;
import com.ravishandev.epicreads.entity.User;
import com.ravishandev.epicreads.util.AppUtil;
import com.ravishandev.epicreads.util.HibernateUtil;
import com.ravishandev.epicreads.validation.Validator;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;

public class UserService {

  public String login(UserDto userDto, @Context HttpServletRequest request) {

    JsonObject resObj = new JsonObject();
    String message = "";
    boolean status = false;

    if (userDto.getEmail() == null) {
      message = "Email Address is Required";
    } else if (userDto.getEmail().isBlank()) {
      message = "Email Address cannot be Empty";
    } else if (!userDto.getEmail().matches(Validator.EMAIL_VALIDATION)) {
      message = "Please provide a valid Email Address";
    } else if (userDto.getPassword() == null) {
      message = "Password is Required";
    } else if (userDto.getPassword().isBlank()) {
      message = "Password cannot be Empty";
    } else if (!userDto.getPassword().matches(Validator.PASSWORD_VALIDATION)) {
      message = "Please Provide the valid Password \n" +
          "The password must be at least 8 characters long and include at least one uppercase letter," +
          "one lowercase letter, one digit, and one special character";
    } else {

      Session hibernateSession = HibernateUtil.getSessionFactory().openSession();
      User user = hibernateSession.createNamedQuery("User.getByEmail", User.class)
          .setParameter("email", userDto.getEmail())
          .getSingleResultOrNull();

      if (user == null) {
        message = "Account not found Please Register First";
      } else {
        if (!user.getPassword().equals(userDto.getPassword())) {
          message = "Invalid Credentials Please Try Again";
        } else {
          HttpSession session = request.getSession(true);
          session.setAttribute("user", user);
          message = "Login Success";
          status = true;
        }
      }

      hibernateSession.close();
    }

    resObj.addProperty("message", message);
    resObj.addProperty("status", status);
    return AppUtil.GSON.toJson(resObj);
  }

  public String signIn(UserDto userDto, @Context HttpServletRequest request) {

    JsonObject resObj = new JsonObject();
    String message = "";
    boolean status = false;

    if (userDto.getFirstName() == null) {
      message = "First Name is Required";
    } else if (userDto.getFirstName().isBlank()) {
      message = "First Name Cannot be Empty";
    } else if (userDto.getLastName() == null) {
      message = "Last Name is Required";
    } else if (userDto.getLastName().isBlank()) {
      message = "Last name cannot be Empty";
    } else if (userDto.getEmail() == null) {
      message = "Email Address is Required";
    } else if (userDto.getEmail().isBlank()) {
      message = "Email Address cannot be empty";
    } else if (!userDto.getEmail().matches(Validator.EMAIL_VALIDATION)) {
      message = "Please provide a valid Email Address";
    } else if (userDto.getPassword() == null) {
      message = "Password is Required";
    } else if (userDto.getPassword().isBlank()) {
      message = "Password cannot be Empty";
    } else if (!userDto.getPassword().matches(Validator.PASSWORD_VALIDATION)) {
      message = "Please provide valid password. \n " +
          "The password must be at least 8 characters long and include at least one uppercase letter, " +
          "one lowercase letter, one digit, and one special character";
    } else if (userDto.getConfirm() == null) {
      message = "Confirm Password is Required";
    } else if (userDto.getConfirm().isBlank()) {
      message = "Please Re Enter the Password";
    } else if (!userDto.getPassword().equals(userDto.getConfirm())) {
      message = "Password does not match";
    } else if (!userDto.isTerms()) {
      message = "Please Accept the Terms";
    } else {

      Session hibernateSession = HibernateUtil.getSessionFactory().openSession();
      User user = hibernateSession.createQuery("FROM User u WHERE u.email=:email", User.class)
          .setParameter("email", userDto.getEmail())
          .getSingleResultOrNull();

      if (user != null) {
        message = "This Email Already Exist Please Log In";
      } else {

        User newUser = new User();
        newUser.setFirstName(userDto.getFirstName());
        newUser.setLastName(userDto.getLastName());
        newUser.setEmail(userDto.getEmail());
        newUser.setPassword(userDto.getPassword());

        Status pending = hibernateSession.createNamedQuery("Status.findByValue", Status.class)
            .setParameter("value", String.valueOf(Status.type.PENDING))
            .getSingleResultOrNull();

        Role usrRole = hibernateSession.createQuery("FROM Role r WHERE r.value=:value", Role.class)
            .setParameter("value", String.valueOf(Role.role.USER))
            .getSingleResultOrNull();

        String verificationCode = AppUtil.generateCode();
        newUser.setVerificationCode(verificationCode);

        newUser.setStatus(pending);
        newUser.setRole(usrRole);

        Transaction transaction = hibernateSession.beginTransaction();
        try {
          hibernateSession.persist(newUser);
          transaction.commit();
          message = "Account Created Successfully!!";
          status = true;
        } catch (HibernateException e) {
          transaction.rollback();
          message = "Account Creation Failed";
        }
      }

      hibernateSession.close();
    }
    resObj.addProperty("message", message);
    resObj.addProperty("status", status);
    return AppUtil.GSON.toJson(resObj);

  }

}
