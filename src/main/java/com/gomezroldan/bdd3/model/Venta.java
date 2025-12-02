package com.gomezroldan.bdd3.model;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Date;
import java.util.List;

@Data
@Document(collection = "ventas")
public class Venta {

    @Id
    private ObjectId id;

    @Field("cliente_id")
    @NotNull(message = "El ID del cliente es obligatorio")
    private ObjectId clienteId; // Mapea a cliente_id

    @Field("cliente_nombre")
    @NotBlank(message = "El nombre del cliente es obligatorio")
    private String clienteNombre; // Mapea a cliente_nombre

    @Field("fecha_venta")
    @NotNull(message = "La fecha de venta es obligatoria")
    private Date fechaVenta; // Mapea a fecha_venta

    @NotBlank(message = "El estado de la venta es obligatorio")
    private String estado;

    @Field("metodo_pago")
    @NotBlank(message = "El método de pago es obligatorio")
    private String metodoPago; // Mapea a metodo_pago

    @Field("total_neto")
    @Min(value = 0, message = "El total neto no puede ser negativo")
    private Double totalNeto; // Mapea a total_neto

    @Field("total_iva")
    @Min(value = 0, message = "El total IVA no puede ser negativo")
    private Double totalIva; // Mapea a total_iva

    @Field("total_final")
    @Min(value = 0, message = "El total final no puede ser negativo")
    private Double totalFinal; // Mapea a total_final

    @Field("items_vendidos")
    @NotNull(message = "La lista de ítems vendidos es obligatoria")
    @Size(min = 1, message = "Una venta debe tener al menos un ítem")
    @Valid
    private List<ItemVendido> itemsVendidos; // Mapea a items_vendidos

    // --- Clase Anidada para los ítems del array ---

    @Data
    public static class ItemVendido {

        @Field("id_producto")
        @NotNull(message = "El ID del producto es obligatorio en cada ítem")
        private ObjectId idProducto; // Mapea a id_producto

        @NotBlank(message = "El nombre del artículo es obligatorio en cada ítem")
        private String articulo;

        @Min(value = 1, message = "La cantidad debe ser al menos 1")
        private Integer cantidad;

        @Field("precio_unitario")
        @Min(value = 0, message = "El precio unitario no puede ser negativo")
        private Double precioUnitario; // Mapea a precio_unitario
    }
}