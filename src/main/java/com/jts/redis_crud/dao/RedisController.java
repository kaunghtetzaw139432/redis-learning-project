package com.jts.redis_crud.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jts.redis_crud.model.Order;
import com.jts.redis_crud.service.OrderService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api")
public class RedisController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/save")
    public Order save(@RequestBody Order order) {
        return orderService.save(order);
    }

    @GetMapping("/findAll")
    public List<Order> findAll() {
        return orderService.all();
    }

    @GetMapping("/findById/{id}")
    public Order findById(@PathVariable int id) {
        return orderService.findOrderById(id);
    }

    @DeleteMapping("/remove/{id}")
    public String remove(@PathVariable int id) {
        return orderService.delete(id);
    }

}
