package cl.vincalia.cupones_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "cupones")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Cupon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String codigo;

    private String descripcion;

    private Double porcentajeDescuento;

    private Double montoFijoDescuento;

    private LocalDate fechaExpiracion;

    private Boolean activo = true;

    private Integer usoMaximo;
}

