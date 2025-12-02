package com.gomezroldan.bdd3.model;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.constraints.NotBlank;

@Data
@Document(collection = "marcas")
public class Marca {

    @Id
    private ObjectId id;

    @NotBlank(message = "El nombre de la marca es obligatorio")
    private String nombre;

    @Field("pais_origen")
    @NotBlank(message = "El país de origen es obligatorio")
    private String paisOrigen; // Mapea a pais_origen

    @Field("sitio_web")
    @NotBlank(message = "El sitio web es obligatorio")
    private String sitioWeb; // Mapea a sitio_web
}