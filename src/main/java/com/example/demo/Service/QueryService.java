package com.example.demo.Service;

import com.example.demo.Model.Query;
import com.example.demo.Repository.QueryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class QueryService {

        @Autowired
        QueryRepository queryRepository;

        public Query addQuery(Query query){
            query.setQueryId(UUID.randomUUID().toString());
            return queryRepository.save(query);
        }

        public List<Query> fetchAllQueries(){
            return queryRepository.findAll();
        }

        public Query getQueryById(String queryId){
            Query query = queryRepository.findById(queryId).orElse(null);

            if (query != null){
                return query;
            }
            return null;
        }

        public Query editQuery(String queryId, Query updatedQuery){
            Query existingQuery = queryRepository.findById(queryId).orElse(null);
            if (existingQuery != null){
                existingQuery.setPicture(updatedQuery.getPicture());
                existingQuery.setCustomerId(updatedQuery.getCustomerId());
                existingQuery.setProblemTitle(updatedQuery.getProblemTitle());
                existingQuery.setProblemDesc(updatedQuery.getProblemDesc());
                return queryRepository.save(existingQuery);
            }
            return null;
        }

        public boolean deleteQuery(String queryId){
            if (queryRepository.existsById(queryId)){
                queryRepository.deleteById(queryId);
                return true;
            }
            return false;
        }

    }

