package com.vizar_app.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PedidoRequest {
    @NotNull(message = "El cliente es obligatorio")
    private Long clienteId;

    @NotNull(message = "La montura es obligatoria")
    private Long monturaId;

    private LocalDate fechaEntregaEstimada;

    private String odEsfera = "0.00";
    private String odCilindro = "0.00";
    private String odEje = "0";
    private String oiEsfera = "0.00";
    private String oiCilindro = "0.00";
    private String oiEje = "0";

    @NotBlank(message = "La distancia interpupilar (DIP) es obligatoria")
    private String dip;

    @NotBlank(message = "El tipo de luna es obligatorio")
    private String tipoLuna;

    private String observaciones;

    @NotNull(message = "El precio de las lunas es obligatorio")
    private BigDecimal precioLunas;

    @NotNull(message = "El adelanto es obligatorio")
    private BigDecimal adelanto;
}
