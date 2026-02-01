package com.example.demo.Service;

import com.example.demo.Model.Employee;
import com.example.demo.Model.Query;
import com.example.demo.Model.QueryAssign;
import com.example.demo.Repository.QueryAssignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class QueryAssignService {

    @Autowired
    QueryAssignRepository queryAssignRepository;

    public QueryAssign addQueryAssign(QueryAssign queryAssign){
        queryAssign.setQueryAssignId(UUID.randomUUID().toString());
        return queryAssignRepository.save(queryAssign);
    }

    public List<QueryAssign> fetchAllQueryAssigns(){
        return queryAssignRepository.findAll();
    }

    public QueryAssign getQueryAssignById(String employeeId){
        QueryAssign queryAssign = queryAssignRepository.findById(employeeId).orElse(null);

        if (queryAssign != null){
            return queryAssign;
        }

        return null;

    }

    public QueryAssign editQueryAssign(String queryAssignId, QueryAssign updatedQueryAssign){
        QueryAssign existingQueryAssign = queryAssignRepository.findById(queryAssignId).orElse(null);
        if (existingQueryAssign != null){
            existingQueryAssign.setQueryId(updatedQueryAssign.getQueryId());
            existingQueryAssign.setAssignedById(updatedQueryAssign.getAssignedById());
            existingQueryAssign.setAssignedToId(updatedQueryAssign.getAssignedToId());
            existingQueryAssign.setStatus(updatedQueryAssign.getStatus());
            return queryAssignRepository.save(existingQueryAssign);
        }
        return null;
    }

    public boolean deleteQueryAssign(String queryAssignId){
        if (queryAssignRepository.existsById(queryAssignId)){
            queryAssignRepository.deleteById(queryAssignId);
            return true;
        }
        return false;
    }

}
