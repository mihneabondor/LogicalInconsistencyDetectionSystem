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
@Document(collection = "studenti")
public class Student {

    @Id
    private String id;

    @Field("id_student")
    private Integer idStudent;

    private String nume;

    @Field("an_studiu")
    private Integer anStudiu;

    @Field("status_academic")
    private String statusAcademic;

    @Field("medie")
    private Double medie;
}
