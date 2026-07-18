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
@Document(collection = "burse")
public class Bursa {

    @Id
    private String id;

    @Field("id_bursa")
    private Integer idBursa;

    @Field("id_student")
    private Integer idStudent;

    @Field("tip_bursa")
    private String tipBursa;
}
