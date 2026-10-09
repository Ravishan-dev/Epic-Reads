package com.ravishandev.epicreads.util;

import java.util.Properties;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.ravishandev.epicreads.entity.Address;
import com.ravishandev.epicreads.entity.Book;
import com.ravishandev.epicreads.entity.Category;
import com.ravishandev.epicreads.entity.City;
import com.ravishandev.epicreads.entity.Role;
import com.ravishandev.epicreads.entity.Seller;
import com.ravishandev.epicreads.entity.Status;
import com.ravishandev.epicreads.entity.Stock;
import com.ravishandev.epicreads.entity.User;

import io.github.cdimascio.dotenv.Dotenv;

public class HibernateUtil {

  private static final SessionFactory sessionFactory;

  static {

    Dotenv dotenv = Dotenv.load();

    String dbUrl = dotenv.get("DB_URL");
    String dbUsername = dotenv.get("DB_USERNAME");
    String dbPassword = dotenv.get("DB_PASSWORD");

    Properties properties = new Properties();

    properties.setProperty("hibernate.connection.url", dbUrl);
    properties.setProperty("hibernate.connection.username", dbUsername);
    properties.setProperty("hibernate.connection.password", dbPassword);

    Configuration configuration = new Configuration();

    configuration.configure();
    configuration.addProperties(properties);
    configuration.addAnnotatedClass(Address.class);
    configuration.addAnnotatedClass(Book.class);
    configuration.addAnnotatedClass(Category.class);
    configuration.addAnnotatedClass(City.class);
    configuration.addAnnotatedClass(Role.class);
    configuration.addAnnotatedClass(Seller.class);
    configuration.addAnnotatedClass(Status.class);
    configuration.addAnnotatedClass(Stock.class);
    configuration.addAnnotatedClass(User.class);

    try {
      sessionFactory = configuration.buildSessionFactory();
    } catch (HibernateException e) {
      throw new RuntimeException("Session Factory Creation Failed..." + e.getMessage());
    }

  }

  public static SessionFactory getSessionFactory() {
    return sessionFactory;
  }

  public static void shutDown() {
    sessionFactory.close();
  }

}
