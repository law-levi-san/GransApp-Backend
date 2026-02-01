package com.example.demo.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "query")
public class Query {
    @Id
    private String queryId;
    private String problemTitle;
    private String problemDesc;
    private String picture;
    private String customerId;
}
