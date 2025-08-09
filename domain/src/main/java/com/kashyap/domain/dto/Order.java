package com.kashyap.domain.dto;

public class Order {
    private String orderId;
    private String orderName;
    private Integer orderQty;
    private Integer orderPrize;

    public Order(){}

    public Order(String orderId, String orderName, Integer orderQty, Integer orderPrize) {
        this.orderId = orderId;
        this.orderName = orderName;
        this.orderQty = orderQty;
        this.orderPrize = orderPrize;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public Integer getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(Integer orderQty) {
        this.orderQty = orderQty;
    }

    public Integer getOrderPrize() {
        return orderPrize;
    }

    public void setOrderPrize(Integer orderPrize) {
        this.orderPrize = orderPrize;
    }
}
