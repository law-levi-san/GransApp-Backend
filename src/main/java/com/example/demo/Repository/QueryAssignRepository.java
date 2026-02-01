package com.example.demo.Repository;

import com.example.demo.Model.QueryAssign;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface QueryAssignRepository extends MongoRepository<QueryAssign, String> {
}
