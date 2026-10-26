package com.ravishandev.epicreads.dto;

public class BookDto {
  private int id;
  private String tittle;
  private String isbn;
  private String description;
  private String author;
  private String Qty;
  private int categoryId;
  private String cetegoryName;
  private String price;

  public int getId() {
    return id;
  }

  public String getTittle() {
    return tittle;
  }

  public String getIsbn() {
    return isbn;
  }

  public String getDesciption() {
    return description;
  }

  public String getAuthor() {
    return author;
  }

  public String getQty() {
    return Qty;
  }

  public int getCategoryId() {
    return categoryId;
  }

  public String getCetegoryName() {
    return cetegoryName;
  }

  public String getPrice() {
    return price;
  }

  public void setId(int id) {
    this.id = id;
  }

  public void setTittle(String tittle) {
    this.tittle = tittle;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }

  public void setDesciption(String desciption) {
    this.description = desciption;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public void setQty(String qty) {
    Qty = qty;
  }

  public void setCategoryId(int categoryId) {
    this.categoryId = categoryId;
  }

  public void setCetegoryName(String cetegoryName) {
    this.cetegoryName = cetegoryName;
  }

  public void setPrice(String price) {
    this.price = price;
  }
}
