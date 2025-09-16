package com.shubham.SpringEcom.controller;

import com.shubham.SpringEcom.model.dto.OrderRequest;
import com.shubham.SpringEcom.model.dto.OrderResponse;
import com.shubham.SpringEcom.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("orders/place")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse orderResponse=orderService.placeOrder(orderRequest);
        return new  ResponseEntity<>(orderResponse, HttpStatus.OK);
    }

    @GetMapping("orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> orderResponses=orderService.getAllOrderResponses();
        return new ResponseEntity<>(orderResponses, HttpStatus.OK);
    }
}
