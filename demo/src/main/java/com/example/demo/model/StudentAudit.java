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
@Document(collection = "studenti_audit")
public class StudentAudit {

    @Id
    private String id;

    @Field("id_istoric")
    private Integer idIstoric;

    @Field("id_student")
    private Integer idStudent;

    @Field("an_studiu")
    private Integer anStudiu;

    @Field("an_academic")
    private String anAcademic;
}
