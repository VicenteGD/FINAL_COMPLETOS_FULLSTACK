package cl.duoc.delivery_service.repository;

import cl.duoc.delivery_service.model.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntregaRepository extends JpaRepository<Entrega, Integer> {

    List<Entrega> findByEstadoEntrega(String estadoEntrega);

    List<Entrega> findByDireccionEntregaContaining(String direccion);
}