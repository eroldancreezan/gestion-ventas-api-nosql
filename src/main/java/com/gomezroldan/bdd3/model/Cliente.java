package com.gomezroldan.bdd3.model;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@Document(collection = "clientes")
public class Cliente {

    @Id
    private ObjectId id;

    @Field("nombre_completo")
    @NotBlank(message = "El nombre completo es obligatorio")
    private String nombreCompleto; // Mapea a nombre_completo

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del email no es válido")
    private String email;

    @Field("telefono")
    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;

    @Field("direccion_envio")
    @NotNull(message = "La dirección de envío es obligatoria")
    @Valid
    private DireccionEnvio direccionEnvio; // Mapea a direccion_envio

    // --- Clase Anidada ---

    @Data
    public static class DireccionEnvio {
        // Los campos internos mantienen su nombre simple si no tienen guiones bajos
        @NotBlank(message = "La calle es obligatoria")
        private String calle;

        @NotBlank(message = "La ciudad es obligatoria")
        private String ciudad;

        @NotBlank(message = "El código postal es obligatorio")
        private String cp;
    }
}