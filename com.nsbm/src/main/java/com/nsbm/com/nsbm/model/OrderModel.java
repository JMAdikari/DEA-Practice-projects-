package com.nsbm.com.nsbm.model;

//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;

//@Entity

public class OrderModel {
    //@Id
    private long id;
    private String orderName;
    private int qty;

    public long getId() {
        return id;
    }

    public OrderModel(long id, String orderName, int qty) {
        this.id = id;
        this.orderName = orderName;
        this.qty = qty;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}
