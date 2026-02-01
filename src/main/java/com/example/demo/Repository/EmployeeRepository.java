package com.example.demo.Repository;

import com.example.demo.Model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository extends MongoRepository<Employee, String> {
    Employee findByEmailId(String emailId);
}
