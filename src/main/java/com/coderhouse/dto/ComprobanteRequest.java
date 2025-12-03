package com.coderhouse.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Schema(
    description = "Request para crear un comprobante",
    requiredProperties = {"cliente", "lineas"}
)
public class ComprobanteRequest {

    @Schema(
        description = "Referencia al cliente que realiza la compra",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ClienteRef cliente;

    @Schema(
        description = "Listado de líneas de comprobante con productos y cantidades",
        requiredMode = Schema.RequiredMode.REQUIRED,
        example = "[{\"cantidad\":2,\"producto\":{\"productoid\":1}}]"
    )
    private List<LineaRequest> lineas;

    @Getter @Setter
    @Schema(description = "Objeto que referencia al cliente por ID")
    public static class ClienteRef {

        @Schema(
            description = "ID del cliente",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
        )
        private Long clienteid;
    }

    @Getter @Setter
    @Schema(description = "Línea de venta del comprobante")
    public static class LineaRequest {

        @Schema(
            description = "Cantidad del producto",
            example = "3",
            requiredMode = Schema.RequiredMode.REQUIRED
        )
        private Integer cantidad;

        @Schema(
            description = "Referencia al producto",
            requiredMode = Schema.RequiredMode.REQUIRED
        )
        private ProductoRef producto;

        @Getter @Setter
        @Schema(description = "Objeto que referencia al producto por ID")
        public static class ProductoRef {

            @Schema(
                description = "ID del producto",
                example = "5",
                requiredMode = Schema.RequiredMode.REQUIRED
            )
            private Long productoid;
        }
    }
}