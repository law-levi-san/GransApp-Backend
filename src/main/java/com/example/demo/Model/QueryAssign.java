package com.example.demo.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "query-assign")
public class QueryAssign {
    @Id
    private String queryAssignId;
    private String queryId;
    private String assignedToId;
    private String assignedById;
    private String status;
}
