package com.d288.tomi.bootstap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.d288.tomi.dao.CustomerRepository;
import com.d288.tomi.dao.DivisionRepository;
import com.d288.tomi.entities.Customer;

@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    private final DivisionRepository divisionRepository;

    public BootStrapData(DivisionRepository divisionRepository, CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // only add sample data when there is only 1 entry in the database, in accordance with the given SQL script
        if(customerRepository.count() == 1) {
            Customer customer = new Customer("Jake", "Jones", "1112 Uphere", "65433", "(654) 345-5433", divisionRepository.findById(67L).get());
            Customer customer2 = new Customer("Phil", "Lupp", "283 Overthehill", "65875", "(875) 537-2314", divisionRepository.findById(43L).get());
            Customer customer3 = new Customer("Dennis", "Chop", "37472 Righthere", "97665", "(777) 777-6578", divisionRepository.findById(87L).get());
            Customer customer4 = new Customer("Alice", "Langua", "2847 Roundabout", "86754", "(000) 111-2252", divisionRepository.findById(45L).get());
            Customer customer5 = new Customer("Alise", "Marina", "777 Somewhere", "88544", "(888) 764-7865", divisionRepository.findById(76L).get());
            customerRepository.save(customer);
            customerRepository.save(customer2);
            customerRepository.save(customer3);
            customerRepository.save(customer4);
            customerRepository.save(customer5);
        }
    }
}

