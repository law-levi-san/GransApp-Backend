package com.example.demo.Controller;

import com.example.demo.Model.RoleEmployee;
import com.example.demo.Service.RoleEmployeeService;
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
@RequestMapping("/api/role-employee")
public class RoleEmployeeController {

    private static final Logger log = LoggerFactory.getLogger(RoleEmployeeController.class);

    @Autowired
    RoleEmployeeService roleEmployeeService;

    @PostMapping("/addRoleEmployee")
    public ResponseEntity<Map<String, Object>> addRoleEmployee(@RequestBody RoleEmployee roleEmployee) {
        Map<String, Object> response = new HashMap<>();
        log.info("Adding new role-employee mapping");

        RoleEmployee added = roleEmployeeService.addRoleEmployee(roleEmployee);
        response.put("roleEmployee", added);
        response.put("status", 200);
        response.put("message", "Role-employee added successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getAllRoleEmployees")
    public ResponseEntity<Map<String, Object>> getAllRoleEmployees(){
        Map<String, Object> response = new HashMap<>();
        log.info("Fetching all role-employee mappings");

        List<RoleEmployee> all = roleEmployeeService.fetchAllRoleEmployees();
        response.put("roleEmployees", all);
        response.put("status", 200);
        response.put("message", "Role-employee mappings fetched successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getRoleEmployee")
    public ResponseEntity<Map<String, Object>> getRoleEmployee(@RequestParam String reId){
        Map<String, Object> response = new HashMap<>();
        if (reId.isEmpty()){
            response.put("error", "ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Fetching role-employee mapping by ID: {}", reId);
        RoleEmployee re = roleEmployeeService.getRoleEmployeeById(reId);
        if (re == null){
            response.put("error", "Mapping not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("roleEmployee", re);
        response.put("status", 200);
        response.put("message", "Role-employee mapping fetched successfully");

        return ResponseEntity.ok(response);
    }

    @PutMapping("/editRoleEmployee")
    public ResponseEntity<Map<String, Object>> editRoleEmployee(@RequestParam String reId,
                                                                @RequestBody RoleEmployee roleEmployee){
        Map<String, Object> response = new HashMap<>();
        if (reId.isEmpty()){
            response.put("error", "ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Editing role-employee mapping with ID: {}", reId);
        RoleEmployee updated = roleEmployeeService.editRoleEmployee(reId, roleEmployee);
        if (updated == null){
            response.put("error", "Mapping not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("roleEmployee", updated);
        response.put("status", 200);
        response.put("message", "Role-employee mapping updated successfully");

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deleteRoleEmployee")
    public ResponseEntity<Map<String, Object>> deleteRoleEmployee(@RequestParam String reId){
        Map<String, Object> response = new HashMap<>();
        if (reId.isEmpty()){
            response.put("error", "ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Deleting role-employee mapping with ID: {}", reId);
        boolean deleted = roleEmployeeService.deleteRoleEmployee(reId);
        if (!deleted){
            response.put("error", "Mapping not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("status", 200);
        response.put("message", "Role-employee mapping deleted successfully");

        return ResponseEntity.ok(response);
    }
}
