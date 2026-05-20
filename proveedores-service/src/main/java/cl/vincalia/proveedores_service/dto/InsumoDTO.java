package cl.vincalia.proveedores_service.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class InsumoDTO {
    private Long id;
    private String nombre;
    private String categoria;
    private String unidadMedida;
    private BigDecimal precioUnitario;
    private Long proveedorId;
}