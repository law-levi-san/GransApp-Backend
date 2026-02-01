package com.example.demo.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "role-employee")
public class RoleEmployee {
    @Id
    private String reId;
    private String roleId;
    private String employeeId;
}
