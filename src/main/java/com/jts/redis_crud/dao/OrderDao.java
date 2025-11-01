package com.jts.redis_crud.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import com.jts.redis_crud.model.Order;

@Repository
public class OrderDao {
    private static final String Hash_KEY = "Order";

    @Autowired
    private RedisTemplate template;

    public Order save(Order order) {
        template.opsForHash().put(Hash_KEY, order.getId(), order);
        return order;
    }

    public List<Order> findAll() {
        return template.opsForHash().values(Hash_KEY);
    }

   public Order findOrderById(int id) {
        Object obj = template.opsForHash().get(Hash_KEY, id);
        if (obj instanceof Order) {
            return (Order) obj;
        } else if (obj != null) {
            // optional: log warning
            System.err.println("Warning: Stored object is not Order, class = " + obj.getClass());
        }
        return null; // null safe
    }

     public String deleteOrder(int id) {
         template.opsForHash().delete(Hash_KEY, id);
         return "Order deleted successfully";

    }

}
