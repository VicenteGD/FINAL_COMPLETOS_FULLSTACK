package cl.carrito.usuarios_service.dto;

import lombok.Data;

@Data
public class ClienteDTO {
    private Long id;
    private String rut;
    private String nombre;
    private String telefono;
    private String direccion;
    private String email;  // del usuario asociado
}