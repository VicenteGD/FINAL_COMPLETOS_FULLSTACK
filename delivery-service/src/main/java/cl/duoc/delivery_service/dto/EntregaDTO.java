package cl.duoc.delivery_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EntregaDTO {

    @NotNull
    private Integer idPedido;

    @NotBlank
    private String direccionEntrega;

    @NotBlank
    private String estadoEntrega;

    @NotBlank
    private String fechaSalida;

    @NotBlank
    private String fechaEntrega;

    @NotNull
    private Integer idRepartidor;
}