package com.d288.tomi.controllers;

import org.springframework.web.bind.annotation.*;
import com.d288.tomi.services.CheckoutService;
import com.d288.tomi.services.Purchase;
import com.d288.tomi.services.PurchaseResponse;

@CrossOrigin("http://vacationbooking.s3-website.us-east-2.amazonaws.com")
@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/purchase")
    public PurchaseResponse placeOrder(@RequestBody Purchase purchase) {
        PurchaseResponse purchaseResponse = checkoutService.placeOrder(purchase);
        return purchaseResponse;
    }
}

