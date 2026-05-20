package cl.duoc.delivery_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RepartidorDTO {

    @NotBlank
    private String nombre;

    @NotBlank
    private String telefono;

    @NotBlank
    private String patenteVehiculo;

    private Boolean disponible;
}