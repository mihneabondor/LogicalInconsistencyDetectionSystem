package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "imprumuturi_biblioteca")
public class ImprumutBiblioteca {

    @Id
    private String id;

    private String studentId;

    private String titluCarte;

    private LocalDate dataImprumut;

    private LocalDate dataReturnare;
}
