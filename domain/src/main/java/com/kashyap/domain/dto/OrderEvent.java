package com.kashyap.domain.dto;

public class OrderEvent {
    private String msg;
    private String status;
    private Order order;

    public OrderEvent() {
    }

    public OrderEvent(String msg, String status, Order order) {
        this.msg = msg;
        this.status = status;
        this.order = order;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
