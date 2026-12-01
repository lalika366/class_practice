package com.westminster.class_practice.demo.productapi;


public class ServiceProduct extends Product implements Discountable {

    private int durationMinutes;
    private String serviceProvider;
    private boolean isOnline;
    private Double discountedPrice;

    public ServiceProduct(int id, String name, int qty, boolean inStock, Double unitPrice, int durationMinutes, String serviceProvider, boolean isOnline) {

        super(id, name, qty, inStock, unitPrice);

        this.durationMinutes = durationMinutes;
        this.serviceProvider = serviceProvider;
        this.isOnline = isOnline;
        this.discountedPrice = unitPrice;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getServiceProvider() {
        return serviceProvider;
    }

    public void setServiceProvider(String serviceProvider) {
        this.serviceProvider = serviceProvider;
    }

    public boolean isOnline() {
        return isOnline;
    }

    public void setOnline(boolean online) {
        isOnline = online;
    }

    @Override
    public String getSummary() {
        return "Service Name: " + getName()
                + ", Provider: " + serviceProvider
                + ", Duration: " + durationMinutes + " minutes"
                + ", Status: " + (isOnline ? "Online" : "Offline");
    }

    @Override
    public String onFulfillOrder() {
        if (getInStock()) {
            return "Service booked successfully";
        }

        return "Service is currently unavailable";
    }

    @Override
    public void applyDiscount(Double rate) {

        if (rate > 15) {
            rate = 15.0;
        }

        discountedPrice =
                getUnitPrice() - (getUnitPrice() * rate / 100);
    }

    @Override
    public Double getDiscountedPrice() {
        return discountedPrice;
    }
}

