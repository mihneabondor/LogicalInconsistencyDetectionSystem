package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "cereri_cazare")
public class CerereCazare {

    @Id
    private String id;

    private String studentId;

    private StatusCerere status;

    public enum StatusCerere {
        APROBATA,
        RESPINSA,
        IN_ASTEPTARE
    }
}
