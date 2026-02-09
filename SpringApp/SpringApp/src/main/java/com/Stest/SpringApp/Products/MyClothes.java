package com.Stest.SpringApp.Products;

public class MyClothes {
    private long id;
    private String type;
    private String brand;

    public MyClothes(long id, String type, String brand, long price) {
        this.id = id;
        this.type = type;
        this.brand = brand;
        this.price = price;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    private long price;
}
