package com.example.demo.Controller;

import com.example.demo.Model.QueryAssign;
import com.example.demo.Service.QueryAssignService;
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
@RequestMapping("/api/query-assign")
public class QueryAssignController {

    private static final Logger log = LoggerFactory.getLogger(QueryAssignController.class);

    @Autowired
    QueryAssignService queryAssignService;

    // ----------- ADD QUERY ASSIGN -----------
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addQueryAssign(@RequestBody QueryAssign queryAssign){
        Map<String, Object> response = new HashMap<>();
        log.info("Adding new query assign");

        QueryAssign added = queryAssignService.addQueryAssign(queryAssign);
        response.put("queryAssign", added);
        response.put("status", 200);
        response.put("message", "Query assign added successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- FETCH ALL QUERY ASSIGNS -----------
    @GetMapping("/getAll")
    public ResponseEntity<Map<String, Object>> getAllQueryAssigns(){
        Map<String, Object> response = new HashMap<>();
        log.info("Fetching all query assigns");

        List<QueryAssign> all = queryAssignService.fetchAllQueryAssigns();
        response.put("queryAssigns", all);
        response.put("status", 200);
        response.put("message", "Query assigns fetched successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- GET QUERY ASSIGN BY ID -----------
    @GetMapping("/get")
    public ResponseEntity<Map<String, Object>> getQueryAssign(@RequestParam String queryAssignId){
        Map<String, Object> response = new HashMap<>();
        if (queryAssignId.isEmpty()){
            response.put("error", "QueryAssign ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Fetching query assign by ID: {}", queryAssignId);
        QueryAssign qa = queryAssignService.getQueryAssignById(queryAssignId);
        if (qa == null){
            response.put("error", "Query assign not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("queryAssign", qa);
        response.put("status", 200);
        response.put("message", "Query assign fetched successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- EDIT QUERY ASSIGN -----------
    @PutMapping("/edit")
    public ResponseEntity<Map<String, Object>> editQueryAssign(@RequestParam String queryAssignId,
                                                               @RequestBody QueryAssign queryAssign){
        Map<String, Object> response = new HashMap<>();
        if (queryAssignId.isEmpty()){
            response.put("error", "QueryAssign ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Editing query assign with ID: {}", queryAssignId);
        QueryAssign updated = queryAssignService.editQueryAssign(queryAssignId, queryAssign);
        if (updated == null){
            response.put("error", "Query assign not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("queryAssign", updated);
        response.put("status", 200);
        response.put("message", "Query assign updated successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- DELETE QUERY ASSIGN -----------
    @DeleteMapping("/delete")
    public ResponseEntity<Map<String, Object>> deleteQueryAssign(@RequestParam String queryAssignId){
        Map<String, Object> response = new HashMap<>();
        if (queryAssignId.isEmpty()){
            response.put("error", "QueryAssign ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Deleting query assign with ID: {}", queryAssignId);
        boolean deleted = queryAssignService.deleteQueryAssign(queryAssignId);
        if (!deleted){
            response.put("error", "Query assign not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("status", 200);
        response.put("message", "Query assign deleted successfully");

        return ResponseEntity.ok(response);
    }
}
