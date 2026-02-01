package com.example.demo.Controller;

import com.example.demo.Model.Query;
import com.example.demo.Service.QueryService;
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
@RequestMapping("/api/query")
public class QueryController {

    private static final Logger log = LoggerFactory.getLogger(QueryController.class);

    @Autowired
    QueryService queryService;

    // ----------- ADD QUERY -----------
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addQuery(@RequestBody Query query){
        Map<String, Object> response = new HashMap<>();
        log.info("Adding new query");

        Query added = queryService.addQuery(query);
        response.put("query", added);
        response.put("status", 200);
        response.put("message", "Query added successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- FETCH ALL QUERIES -----------
    @GetMapping("/getAll")
    public ResponseEntity<Map<String, Object>> getAllQueries(){
        Map<String, Object> response = new HashMap<>();
        log.info("Fetching all queries");

        List<Query> all = queryService.fetchAllQueries();
        response.put("queries", all);
        response.put("status", 200);
        response.put("message", "Queries fetched successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- GET QUERY BY ID -----------
    @GetMapping("/get")
    public ResponseEntity<Map<String, Object>> getQuery(@RequestParam String queryId){
        Map<String, Object> response = new HashMap<>();
        if (queryId.isEmpty()){
            response.put("error", "Query ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Fetching query by ID: {}", queryId);
        Query query = queryService.getQueryById(queryId);
        if (query == null){
            response.put("error", "Query not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("query", query);
        response.put("status", 200);
        response.put("message", "Query fetched successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- EDIT QUERY -----------
    @PutMapping("/edit")
    public ResponseEntity<Map<String, Object>> editQuery(@RequestParam String queryId,
                                                         @RequestBody Query updatedQuery){
        Map<String, Object> response = new HashMap<>();
        if (queryId.isEmpty()){
            response.put("error", "Query ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Editing query with ID: {}", queryId);
        Query edited = queryService.editQuery(queryId, updatedQuery);
        if (edited == null){
            response.put("error", "Query not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("query", edited);
        response.put("status", 200);
        response.put("message", "Query updated successfully");

        return ResponseEntity.ok(response);
    }

    // ----------- DELETE QUERY -----------
    @DeleteMapping("/delete")
    public ResponseEntity<Map<String, Object>> deleteQuery(@RequestParam String queryId){
        Map<String, Object> response = new HashMap<>();
        if (queryId.isEmpty()){
            response.put("error", "Query ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Deleting query with ID: {}", queryId);
        boolean deleted = queryService.deleteQuery(queryId);
        if (!deleted){
            response.put("error", "Query not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("status", 200);
        response.put("message", "Query deleted successfully");

        return ResponseEntity.ok(response);
    }
}
