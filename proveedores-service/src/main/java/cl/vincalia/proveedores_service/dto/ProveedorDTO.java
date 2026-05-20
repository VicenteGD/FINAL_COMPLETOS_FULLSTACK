package cl.vincalia.proveedores_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class ProveedorDTO {
    private Long id;
    private String rut;
    private String nombre;
    private String contacto;
    private String telefono;
    private String email;
    private String direccion;
    private Boolean activo;
    private List<InsumoDTO> insumos;
}