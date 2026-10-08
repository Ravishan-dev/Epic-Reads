package com.ravishandev.epicreads.util;

import java.util.Properties;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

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

    try {
      sessionFactory = configuration.configure().buildSessionFactory();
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
