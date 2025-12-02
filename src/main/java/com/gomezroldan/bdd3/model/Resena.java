package com.gomezroldan.bdd3.model;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Date;

@Data
@Document(collection = "resenas")
public class Resena {

    @Id
    private ObjectId id;

    @Field("cliente_id")
    @NotNull(message = "El ID del cliente es obligatorio")
    private ObjectId clienteId; // Mapea a cliente_id

    @Field("producto_id")
    @NotNull(message = "El ID del producto es obligatorio")
    private ObjectId productoId; // Mapea a producto_id

    @Field("nombre_cliente")
    @NotBlank(message = "El nombre del cliente es obligatorio")
    private String nombreCliente; // Mapea a nombre_cliente

    @Field("nombre_producto")
    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombreProducto; // Mapea a nombre_producto

    @Min(value = 1, message = "La calificación debe ser al menos 1")
    @Max(value = 5, message = "La calificación no puede exceder 5")
    @NotNull(message = "La calificación es obligatoria")
    private Integer calificacion;

    @NotBlank(message = "El comentario es obligatorio")
    private String comentario;

    @NotNull(message = "La fecha de la reseña es obligatoria")
    private Date fecha;

    @Field("util_count")
    @NotNull(message = "El conteo de 'útil' es obligatorio")
    @Min(value = 0, message = "El conteo de útil no puede ser negativo")
    private Integer utilCount; // Mapea a util_count
}