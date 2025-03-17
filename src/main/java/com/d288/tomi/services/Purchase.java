package com.d288.tomi.services;


import lombok.Data;
import com.d288.tomi.entities.Cart;
import com.d288.tomi.entities.CartItem;

import java.util.Set;

@Data
public class Purchase {

    private Cart cart;
    private Set<CartItem> cartItems;

}

