package com.example.demo.Service;

import com.example.demo.Model.Role;
import com.example.demo.Repository.RoleRepository;
import org.apache.juli.logging.LogFactory;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

@Service
public class RoleService {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(RoleService.class);

    @Autowired
    RoleRepository roleRepository;

    public Role addRole(Role role){
        role.setRoleId(UUID.randomUUID().toString());
        return roleRepository.save(role);
    }

    public List<Role> fetchAllRoles(){
        return roleRepository.findAll();
    }

    public String getRoleName(String roleId){
        Role role = roleRepository.findById(roleId).orElse(null);

        if (role != null){
            return role.getRoleName();
        }
        return "role not found";
    }

    public Role editRole(String roleId, Role updatedRole){
        Role existingRole = roleRepository.findById(roleId).orElse(null);
        if (existingRole != null){
            existingRole.setRoleName(updatedRole.getRoleName());
            return roleRepository.save(existingRole);
        }
        return null;
    }

  public boolean deleteRole(String roleId){
        if (roleRepository.existsById(roleId)){
            roleRepository.deleteById(roleId);
            return true;
        }
        return false;
    }


}
