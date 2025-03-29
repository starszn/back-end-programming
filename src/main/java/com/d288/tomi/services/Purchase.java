package com.d288.tomi.services;


import lombok.Data;
import com.d288.tomi.entities.Cart;
import com.d288.tomi.entities.CartItem;
import com.d288.tomi.entities.Customer;
import lombok.Getter;
import lombok.Setter;


import java.util.Set;
@Getter
@Setter
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}

//@Data

