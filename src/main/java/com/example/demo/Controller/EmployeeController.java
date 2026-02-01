package com.example.demo.Controller;

import com.example.demo.Model.Employee;
import com.example.demo.Service.EmployeeService;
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
@RequestMapping("/api/employee")
public class EmployeeController {

    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/addEmployee")
    public ResponseEntity<Map<String, Object>> addEmployee(@RequestBody Employee employee){
        Map<String, Object> response = new HashMap<>();
        log.info("Adding new employee");

        Employee addedEmployee = employeeService.addEmployee(employee);
        response.put("employee", addedEmployee);
        response.put("status", 200);
        response.put("message", "Employee added successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getAllEmployees")
    public ResponseEntity<Map<String, Object>> getAllEmployees(){
        Map<String, Object> response = new HashMap<>();
        log.info("Fetching all employees");

        List<Employee> employees = employeeService.fetchAllEmployees();
        response.put("employees", employees);
        response.put("status", 200);
        response.put("message", "Employees fetched successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getEmployeeById")
    public ResponseEntity<Map<String, Object>> getEmployeeById(@RequestParam String employeeId){
        Map<String, Object> response = new HashMap<>();

        if (employeeId.isEmpty()){
            response.put("error", "Employee ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Fetching employee name for ID: {}", employeeId);
        Employee employee = employeeService.getEmployeeById(employeeId);

        response.put("employee details", employee);
        response.put("status", 200);
        response.put("message", "Employee fetched successfully");

        return ResponseEntity.ok(response);
    }

    @PutMapping("/editEmployee")
    public ResponseEntity<Map<String, Object>> editEmployee(@RequestParam String employeeId,
                                                            @RequestBody Employee employee){
        Map<String, Object> response = new HashMap<>();

        if (employeeId.isEmpty()){
            response.put("error", "Employee ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Editing employee with ID: {}", employeeId);
        Employee updatedEmployee = employeeService.editEmployee(employeeId, employee);

        if (updatedEmployee == null){
            response.put("error", "Employee not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("employee", updatedEmployee);
        response.put("status", 200);
        response.put("message", "Employee updated successfully");

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deleteEmployee")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@RequestParam String employeeId){
        Map<String, Object> response = new HashMap<>();

        if (employeeId.isEmpty()){
            response.put("error", "Employee ID not provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Deleting employee with ID: {}", employeeId);
        boolean deleted = employeeService.deleteEmployee(employeeId);

        if (!deleted){
            response.put("error", "Employee not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("status", 200);
        response.put("message", "Employee deleted successfully");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> loginRequest) {
        Map<String, Object> response = new HashMap<>();

        String email = loginRequest.get("emailId");
        String password = loginRequest.get("password");

        if (email == null || password == null) {
            response.put("error", "Email and password must be provided");
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Employee login attempt: {}", email);
        Employee employee = employeeService.login(email, password);

        if (employee == null) {
            response.put("error", "Invalid email or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        response.put("employee", employee);
        response.put("status", 200);
        response.put("message", "Login successful");

        return ResponseEntity.ok(response);
    }

}
