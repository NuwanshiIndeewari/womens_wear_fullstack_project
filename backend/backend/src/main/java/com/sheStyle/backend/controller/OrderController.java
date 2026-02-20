package com.sheStyle.backend.controller;

import com.sheStyle.backend.model.Order;
import com.sheStyle.backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public Order placeOrder(@RequestBody Order order){
        return service.placeOrder(order);
    }

    @GetMapping
    public List<Order> getOrders(){
        return service.getOrders();
    }
}
