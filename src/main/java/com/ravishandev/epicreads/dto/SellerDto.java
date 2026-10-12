package com.ravishandev.epicreads.dto;

public class SellerDto {

  private String companyName;
  private String companyEmail;
  private String companyMobile;
  private String password;
  private String confirm;
  private boolean terms;

  public String getCompanyName() {
    return companyName;
  }

  public String getCompanyEmail() {
    return companyEmail;
  }

  public String getCompanyMobile() {
    return companyMobile;
  }

  public String getPassword() {
    return password;
  }

  public String getConfirm() {
    return confirm;
  }

  public boolean isTerms() {
    return terms;
  }

  public void setCompanyName(String companyName) {
    this.companyName = companyName;
  }

  public void setCompanyEmail(String companyEmail) {
    this.companyEmail = companyEmail;
  }

  public void setCompanyMobile(String companyMobile) {
    this.companyMobile = companyMobile;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public void setConfirm(String confirm) {
    this.confirm = confirm;
  }
}
