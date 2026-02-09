package com.Stest.SpringApp.Products;

public class Electronics {
    private long product_id;
    private String product_type;
    private String product_brand;
    private long price;
    private int quantity;

    public Electronics(long product_id, String product_type, String product_brand, long price, int quantity) {
        this.product_id = product_id;
        this.product_type = product_type;
        this.product_brand = product_brand;
        this.price = price;
        this.quantity = quantity;
    }

    public long getProduct_id() {
        return product_id;
    }

    public void setProduct_id(long product_id) {
        this.product_id = product_id;
    }

    public String getProduct_type() {
        return product_type;
    }

    public void setProduct_type(String product_type) {
        this.product_type = product_type;
    }

    public String getProduct_brand() {
        return product_brand;
    }

    public void setProduct_brand(String product_brand) {
        this.product_brand = product_brand;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
