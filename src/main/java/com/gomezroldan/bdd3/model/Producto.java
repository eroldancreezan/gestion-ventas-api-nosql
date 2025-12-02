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

@Data
@Document(collection = "productos")
public class Producto {

    @Id
    private ObjectId id;

    @NotBlank(message = "El artículo es obligatorio")
    private String articulo;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotNull(message = "La categoría es obligatoria")
    @Valid
    private Categoria categoria;

    @NotNull(message = "Los códigos son obligatorios")
    @Valid
    private Codigos codigos;

    @NotNull(message = "La marca es obligatoria")
    @Valid
    private MarcaRef marca; // Usamos MarcaRef para evitar conflicto de nombres

    @Field("precio_base_compra")
    @Min(value = 0, message = "El precio base de compra no puede ser negativo")
    private Double precioBaseCompra; // Mapea a precio_base_compra

    @Field("precio_venta_final")
    @Min(value = 0, message = "El precio de venta final no puede ser negativo")
    private Double precioVentaFinal; // Mapea a precio_venta_final

    @Field("iva_porcentaje")
    @Min(value = 0, message = "El porcentaje de IVA no puede ser negativo")
    private Double ivaPorcentaje; // Mapea a iva_porcentaje

    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @Valid
    private ProveedorRef proveedor; // Usamos ProveedorRef

    @Field("stock_minimo")
    private Integer stockMinimo; // Mapea a stock_minimo

    private String imagen;

    // --- Clases Anidadas ---

    @Data
    public static class Categoria {
        @Field("categoria_ppal")
        @NotBlank(message = "La categoría principal es obligatoria")
        private String categoriaPpal; // Mapea a categoria_ppal

        @NotBlank(message = "La subcategoría es obligatoria")
        private String subcategoria;

        private String subsubcategoria;
    }

    @Data
    public static class Codigos {
        @Field("part_number")
        @NotBlank(message = "El Part Number es obligatorio")
        private String partNumber; // Mapea a part_number

        @Field("codigo_barras")
        private String codigoBarras; // Mapea a codigo_barras

        @Field("codigo_mayorista")
        private String codigoMayorista; // Mapea a codigo_mayorista
    }

    // Marca incrustada/referencia
    @Data
    public static class MarcaRef {
        @NotBlank(message = "El nombre de la marca es obligatorio")
        private String nombre;

        @Field("id_marca")
        private String idMarca; // Mapea a id_marca
    }

    // Proveedor incrustado/referencia
    @Data
    public static class ProveedorRef {
        @NotBlank(message = "La empresa es obligatoria")
        private String empresa;

        @Field("id_proveedor")
        @NotNull(message = "El ID del proveedor es obligatorio")
        private ObjectId idProveedor; // Mapea a id_proveedor

        @NotBlank(message = "El país del proveedor es obligatorio")
        private String pais;
    }
}