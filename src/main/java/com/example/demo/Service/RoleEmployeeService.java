package com.example.demo.Service;

import com.example.demo.Model.RoleEmployee;
import com.example.demo.Repository.RoleEmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RoleEmployeeService {

    @Autowired
    RoleEmployeeRepository roleEmployeeRepository;

    public RoleEmployee addRoleEmployee(RoleEmployee roleEmployee){
        roleEmployee.setReId(UUID.randomUUID().toString());
        return roleEmployeeRepository.save(roleEmployee);
    }

    public List<RoleEmployee> fetchAllRoleEmployees(){
        return roleEmployeeRepository.findAll();
    }

    public RoleEmployee getRoleEmployeeById(String reId){
        return roleEmployeeRepository.findById(reId).orElse(null);
    }

    public RoleEmployee editRoleEmployee(String reId, RoleEmployee updatedRoleEmployee){
        RoleEmployee existing = roleEmployeeRepository.findById(reId).orElse(null);
        if (existing != null){
            existing.setEmployeeId(updatedRoleEmployee.getEmployeeId());
            existing.setRoleId(updatedRoleEmployee.getRoleId());
            return roleEmployeeRepository.save(existing);
        }
        return null;
    }

    public boolean deleteRoleEmployee(String reId){
        if (roleEmployeeRepository.existsById(reId)){
            roleEmployeeRepository.deleteById(reId);
            return true;
        }
        return false;
    }
}
