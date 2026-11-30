package com.westminster.class_practice.demo.productapi;

import java.time.LocalDate;
import java.time.Period;

public class Person {
  private int id;
  private String name;
  private LocalDate birthdate;


  public Person(int id, String name, LocalDate birthdate ){
    this.id = id;
    this.name = name;
    this.birthdate = birthdate;
  }




  String calculateAge() {
    LocalDate now = LocalDate.now();
    Period period = Period.between(birthdate, now);
    int years = period.getYears();
    return String.join(" ", "Person born in", this.birthdate.toString(), "is", String.valueOf(years), "old today");
  }
}
