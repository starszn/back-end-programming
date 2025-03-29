package com.d288.tomi.services;

import com.d288.tomi.entities.Customer;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.d288.tomi.dao.CartRepository;
import com.d288.tomi.entities.Cart;
import com.d288.tomi.entities.CartItem;
import com.d288.tomi.entities.StatusType;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpt implements CheckoutService {

    private CartRepository cartRepository;


    public CheckoutServiceImpt(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        // retrieve data for cart and cartItems
        Cart cart = purchase.getCart();

        //populate cart with cartItems
        Set<CartItem> cartItems = purchase.getCartItems();
        cartItems.forEach(item -> cart.add(item));

        // Display an error message to the Order confirmation page
        if (cartItems.isEmpty()) {
            return new PurchaseResponse("CART IS EMPTY, PLEASE ADD ITEMS. NOTHING HAS BEEN SAVED TO DATABASE.");
        }

        // associate cart with cartItems
        //cartItems.forEach(item -> cart.add(item));


        // generate order tracking number and set cart.orderTrackingNumber
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // set cart.status to "ordered"
        cart.setStatus(StatusType.ordered);
        //Customer customer= purchase.getCustomer();
        //Object add = customer.add;

        // save cart to the database
        cartRepository.save(cart);

        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}


