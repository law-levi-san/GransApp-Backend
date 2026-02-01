package com.example.demo.Controller;

import com.example.demo.Model.Customer;
import com.example.demo.Service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    @Autowired
    CustomerService customerService;

    // ----------- ADD CUSTOMER -----------
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addCustomer(@RequestBody Customer customer){
        Map<String, Object> response = new HashMap<>();
        log.info("Adding new customer");

        Customer added = customerService.addCustomer(customer);
        response.put("customer", added);
        response.put("status", 200);
        response.put("message", "Customer added successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- FETCH ALL CUSTOMERS -----------
    @GetMapping("/getAll")
    public ResponseEntity<Map<String, Object>> getAllCustomers(){
        Map<String, Object> response = new HashMap<>();
        log.info("Fetching all customers");

        List<Customer> all = customerService.fetchAllCustomers();
        response.put("customers", all);
        response.put("status", 200);
        response.put("message", "Customers fetched successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- GET CUSTOMER BY ID -----------
    @GetMapping("/get")
    public ResponseEntity<Map<String, Object>> getCustomer(@RequestParam String customerId){
        Map<String, Object> response = new HashMap<>();
        if (customerId.isEmpty()){
            response.put("error", "Customer ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Fetching customer by ID: {}", customerId);
        Customer customer = customerService.getCustomerById(customerId);
        if (customer == null){
            response.put("error", "Customer not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("customer", customer);
        response.put("status", 200);
        response.put("message", "Customer fetched successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- EDIT CUSTOMER -----------
    @PutMapping("/edit")
    public ResponseEntity<Map<String, Object>> editCustomer(@RequestParam String customerId,
                                                            @RequestBody Customer updatedCustomer){
        Map<String, Object> response = new HashMap<>();
        if (customerId.isEmpty()){
            response.put("error", "Customer ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Editing customer with ID: {}", customerId);
        Customer edited = customerService.editCustomer(customerId, updatedCustomer);
        if (edited == null){
            response.put("error", "Customer not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("customer", edited);
        response.put("status", 200);
        response.put("message", "Customer updated successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- DELETE CUSTOMER -----------
    @DeleteMapping("/delete")
    public ResponseEntity<Map<String, Object>> deleteCustomer(@RequestParam String customerId){
        Map<String, Object> response = new HashMap<>();
        if (customerId.isEmpty()){
            response.put("error", "Customer ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Deleting customer with ID: {}", customerId);
        boolean deleted = customerService.deleteCustomer(customerId);
        if (!deleted){
            response.put("error", "Customer not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("status", 200);
        response.put("message", "Customer deleted successfully");

        return ResponseEntity.ok(response);
    }
}
