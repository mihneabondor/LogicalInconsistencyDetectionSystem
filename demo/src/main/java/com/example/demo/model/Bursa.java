package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "burse")
public class Bursa {

    @Id
    private String id;

    private String studentId;

    private TipBursa tipBursa;

    public enum TipBursa {
        SOCIALA,
        PERFORMANTA
    }
}
