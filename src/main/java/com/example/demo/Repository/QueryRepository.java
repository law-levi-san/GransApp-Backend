package com.example.demo.Repository;

import com.example.demo.Model.Query;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface QueryRepository extends MongoRepository<Query, String> {
}
