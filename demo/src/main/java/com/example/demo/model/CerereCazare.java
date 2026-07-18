package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "cereri_cazare")
public class CerereCazare {

    @Id
    private String id;

    @Field("id_cerere")
    private Integer idCerere;

    @Field("id_student")
    private Integer idStudent;

    @Field("status_cerere")
    private String statusCerere;
}
