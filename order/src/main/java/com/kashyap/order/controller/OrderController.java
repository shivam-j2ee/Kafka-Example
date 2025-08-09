package com.kashyap.order.controller;

import com.kashyap.domain.dto.Order;
import com.kashyap.domain.dto.OrderEvent;
import com.kashyap.order.service.OrderProducer;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    private OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/orders")
    public String placeOrder(@RequestBody Order order){

        order.setOrderId(UUID.randomUUID().toString());
        OrderEvent event = new OrderEvent();
        event.setStatus("PENDING");
        event.setMsg("order state is in pending state");
        event.setOrder(order);
        producer.sendMsg(event);
        return "Success";
    }
}
