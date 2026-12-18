package com.vizar_app.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
@Data
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_orden", nullable = false, unique = true, length = 25)
    private String codigoOrden;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "fecha_entrega_estimada")
    private LocalDate fechaEntregaEstimada;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "montura_id", nullable = false)
    private Montura montura;

    @Column(name = "od_esfera", nullable = false, length = 15)
    private String odEsfera = "0.00";

    @Column(name = "od_cilindro", nullable = false, length = 15)
    private String odCilindro = "0.00";

    @Column(name = "od_eje", nullable = false, length = 15)
    private String odEje = "0";

    @Column(name = "oi_esfera", nullable = false, length = 15)
    private String oiEsfera = "0.00";

    @Column(name = "oi_cilindro", nullable = false, length = 15)
    private String oiCilindro = "0.00";

    @Column(name = "oi_eje", nullable = false, length = 15)
    private String oiEje = "0";

    @Column(nullable = false, length = 15)
    private String dip;

    @Column(name = "tipo_luna", nullable = false, length = 60)
    private String tipoLuna;

    @Column(length = 255)
    private String observaciones;

    @Column(name = "precio_montura", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioMontura;

    @Column(name = "precio_lunas", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioLunas;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal adelanto;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal saldo;

    @Column(nullable = false, length = 25)
    private String estado = "PENDIENTE";
}
