package cl.carrito.usuarios_service.dto;

import lombok.Data;

@Data
public class UsuarioDTO {
    private Long id;
    private String email;
    private String rol;
    private Boolean activo;
}