package cl.duoc.delivery_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "entregas")
@Data
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEntrega;

    private Integer idPedido;

    private String direccionEntrega;

    private String estadoEntrega;

    private String fechaSalida;

    private String fechaEntrega;

    @ManyToOne
    @JoinColumn(name = "id_repartidor")
    private Repartidor repartidor;
}