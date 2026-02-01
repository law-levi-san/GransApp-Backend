package com.example.demo.Service;

import com.example.demo.Model.Employee;
import com.example.demo.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public Employee addEmployee(Employee employee){
        employee.setEmployeeId(UUID.randomUUID().toString());
        return employeeRepository.save(employee);
    }

    public List<Employee> fetchAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(String employeeId){
        Employee employee = employeeRepository.findById(employeeId).orElse(null);

        if (employee != null){
            return employee;
        }

        return null;

    }

    public Employee editEmployee(String employeeId, Employee updatedEmployee){
        Employee existingEmployee = employeeRepository.findById(employeeId).orElse(null);
        if (existingEmployee != null){
            existingEmployee.setName(updatedEmployee.getName());
            existingEmployee.setEmailId(updatedEmployee.getEmailId());
            existingEmployee.setPassword(updatedEmployee.getPassword());
            return employeeRepository.save(existingEmployee);
        }
        return null;
    }

    public boolean deleteEmployee(String employeeId){
        if (employeeRepository.existsById(employeeId)){
            employeeRepository.deleteById(employeeId);
            return true;
        }
        return false;
    }

    public Employee login(String emailId, String password) {
        Employee employee = employeeRepository.findByEmailId(emailId);

        if (employee != null && employee.getPassword().equals(password)) {
            return employee;
        }
        return null;
    }

}
