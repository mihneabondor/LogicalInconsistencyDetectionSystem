package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "imprumuturi_biblioteca")
public class ImprumutBiblioteca {

    @Id
    private String id;

    @Field("id_imprumut")
    private Integer idImprumut;

    @Field("id_student")
    private Integer idStudent;

    @Field("titlu_carte")
    private String titluCarte;

    @Field("data_imprumut")
    private LocalDateTime dataImprumut;

    @Field("data_retur")
    private LocalDateTime dataRetur;
}
