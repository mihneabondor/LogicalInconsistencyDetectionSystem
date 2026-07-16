package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "cazari")
public class Cazare {

    @Id
    private String id;

    private String studentId;

    private String cameraId;

    private Double discount;

    private StatusCazare status;

    public enum StatusCazare {
        ACTIV,
        INCHEIAT
    }
}
