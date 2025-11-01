package com.jts.redis_crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import com.jts.redis_crud.exception.OrderNotFoundException;
import com.jts.redis_crud.model.Order;
import com.jts.redis_crud.repos.OrderRepo;

@Service
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;

    public Order save(Order order) {
        Order order2 = new Order();
        order2.setDetails(order.getDetails());
        order2.setPrice(order.getPrice());
        order2.setQty(order.getQty());
        return orderRepo.save(order2);
    }

    @Cacheable(value = "order")
    public List<Order> all() {
        return orderRepo.findAll();

    }

   @Cacheable(value = "order", key = "#id", condition = "#id >= 4")
public Order findOrderById(int id) {
    return orderRepo.findById(id)
            .orElseThrow(() -> new OrderNotFoundException("No order with that id"));
}


    @Caching(evict = {
            @CacheEvict(value = "order", allEntries = true),
            @CacheEvict(value = "order", key = "#id")
    })
    public String delete(int id) {
        orderRepo.deleteById(id);
        return "Order deleted successfully";
    }
}
