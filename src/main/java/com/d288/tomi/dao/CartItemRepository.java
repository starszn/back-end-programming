package com.d288.tomi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.d288.tomi.entities.CartItem;

@CrossOrigin

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
