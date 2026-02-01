package com.example.demo.Service;

import com.example.demo.Model.Customer;
import com.example.demo.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CustomerService {

        @Autowired
        CustomerRepository customerRepository;

        public Customer addCustomer(Customer customer){
            customer.setCustomerId(UUID.randomUUID().toString());
            return customerRepository.save(customer);
        }

        public List<Customer> fetchAllCustomers(){
            return customerRepository.findAll();
        }

        public Customer getCustomerById(String customerId){
            Customer customer = customerRepository.findById(customerId).orElse(null);

            if (customer != null){
                return customer;
            }
            return null;
        }

        public Customer editCustomer(String customerId, Customer updatedCustomer){
            Customer existingCustomer = customerRepository.findById(customerId).orElse(null);
            if (existingCustomer != null){
                existingCustomer.setName(updatedCustomer.getName());
                existingCustomer.setCustomerId(updatedCustomer.getCustomerId());
                existingCustomer.setEmail(updatedCustomer.getEmail());
                existingCustomer.setPhoneNumber(updatedCustomer.getPhoneNumber());
                existingCustomer.setCompanyName(updatedCustomer.getCompanyName());
                return customerRepository.save(existingCustomer);
            }
            return null;
        }

        public boolean deleteCustomer(String customerId){
            if (customerRepository.existsById(customerId)){
                customerRepository.deleteById(customerId);
                return true;
            }
            return false;
        }

    }
