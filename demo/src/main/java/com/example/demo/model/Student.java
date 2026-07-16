package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "studenti")
public class Student {

    @Id
    private String id;

    private String nume;

    private Integer anStudiuCurent;

    private StatusAcademic statusAcademic;

    private Double medieGenerala;

    public enum StatusAcademic {
        ACTIV,
        EXMATRICULAT,
        RETRAS,
        ABSOLVENT
    }
}
