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
@Document(collection = "camere")
public class Camera {

    @Id
    private String id;

    @Field("id_camera")
    private Integer idCamera;

    @Field("numar_camera")
    private String numarCamera;

    @Field("capacitate")
    private Integer capacitate;
}
