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
@Document(collection = "taxe_camin")
public class TaxaCamin {

    @Id
    private String id;

    @Field("id_taxa")
    private Integer idTaxa;

    @Field("id_student")
    private Integer idStudent;

    @Field("suma_restanta")
    private Double sumaRestanta;
}
