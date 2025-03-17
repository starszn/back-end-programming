package com.d288.tomi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.d288.tomi.entities.Customer;


@CrossOrigin("http://vacationbooking.s3-website.us-east-2.amazonaws.com")
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
