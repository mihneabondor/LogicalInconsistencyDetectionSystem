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
@Document(collection = "cazari")
public class Cazare {

    @Id
    private String id;

    @Field("id_cazare")
    private Integer idCazare;

    @Field("id_student")
    private Integer idStudent;

    @Field("id_camera")
    private Integer idCamera;

    private Double discount;

    @Field("status_cazare")
    private String statusCazare;
}
