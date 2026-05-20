package cl.vincalia.cupones_service.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CuponDTO {
    private Long id;
    private String codigo;
    private String descripcion;
    private Double porcentajeDescuento;
    private Double montoFijoDescuento;
    private LocalDate fechaExpiracion;
    private Boolean activo;
    private Integer usoMaximo;
}
