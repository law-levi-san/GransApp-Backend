package com.example.demo.Repository;

import com.example.demo.Model.RoleEmployee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleEmployeeRepository extends MongoRepository<RoleEmployee, String> {
}
