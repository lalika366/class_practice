package com.westminster.class_practice.demo.productapi;


public interface Discountable {
    void applyDiscount(Double rate);
    Double getDiscountedPrice();
}
