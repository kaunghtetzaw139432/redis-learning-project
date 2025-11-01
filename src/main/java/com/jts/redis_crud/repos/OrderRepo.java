package com.jts.redis_crud.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jts.redis_crud.model.Order; // <-- must import

@Repository
public interface OrderRepo extends JpaRepository<Order,Integer> {

}
