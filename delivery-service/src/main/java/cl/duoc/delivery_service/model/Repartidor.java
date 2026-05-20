package cl.duoc.delivery_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "repartidores")
@Data
public class Repartidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idRepartidor;

    private String nombre;

    private String telefono;

    private String patenteVehiculo;

    private Boolean disponible;
}