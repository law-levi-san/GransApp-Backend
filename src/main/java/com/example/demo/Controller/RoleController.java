package com.example.demo.Controller;

import com.example.demo.Model.Role;
import com.example.demo.Service.RoleService;
import org.apache.coyote.Response;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private static final org.slf4j.Logger log =
            LoggerFactory.getLogger(RoleController.class);

    @Autowired
    RoleService roleService;


    // add new role
    @PostMapping("/createRole")
    public ResponseEntity<Map<String, Object>> addRole(@RequestBody Role role){

        Map<String, Object> response = new HashMap<>();

        log.info("Adding new role: {}", role.getRoleName());

        Role addedRole = roleService.addRole(role);

        response.put("role", addedRole);
        response.put("status", 200);
        response.put("message", "role added successfully");

        return ResponseEntity.ok(response);
    }

    //fetch all roles
    @GetMapping("/getAllRoles")
    public ResponseEntity<Map<String, Object>> getAllRoles(){
        Map<String, Object> response = new HashMap<>();
        log.info("Fetching all roles");

        List<Role> fetchAllRoles = roleService.fetchAllRoles();

        response.put("roles: ", fetchAllRoles);
        response.put("status: ", 200);
        response.put("message: ", "roles fetched successfully");

        return ResponseEntity.ok(response);
    }

    //get specific role using role id
    @GetMapping("/getRoleName")
    public ResponseEntity<Map<String, Object>> getRoleName(@RequestParam String roleId){
        Map<String, Object> response = new HashMap<>();

        if (roleId.isEmpty()){
            response.put("error: ", "role id not given");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("fetching role name using role id");
        String roleName = roleService.getRoleName(roleId);

        response.put("roles: ", roleName);
        response.put("status: ", 200);
        response.put("message: ", "role fetched successfully");

        return ResponseEntity.ok(response);

    }

    @PutMapping("/editRole")
    public ResponseEntity<Map<String, Object>> editRole(@RequestParam String roleId,
                                                        @RequestBody Role role){
        Map<String, Object> response = new HashMap<>();

        if (roleId.isEmpty()){
            response.put("error", "role id not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Editing role with id: {}", roleId);
        Role updatedRole = roleService.editRole(roleId, role);

        if (updatedRole == null){
            response.put("error", "role not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("role", updatedRole);
        response.put("status", 200);
        response.put("message", "role updated successfully");

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deleteRole")
    public ResponseEntity<Map<String, Object>> deleteRole(@RequestParam String roleId){
        Map<String, Object> response = new HashMap<>();

        if (roleId.isEmpty()){
            response.put("error", "role id not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Deleting role with id: {}", roleId);
        boolean deleted = roleService.deleteRole(roleId);

        if (!deleted){
            response.put("error", "role not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("status", 200);
        response.put("message", "role deleted successfully");

        return ResponseEntity.ok(response);
    }

}
