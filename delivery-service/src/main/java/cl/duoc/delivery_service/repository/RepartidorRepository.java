package cl.duoc.delivery_service.repository;

import cl.duoc.delivery_service.model.Repartidor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepartidorRepository extends JpaRepository<Repartidor, Integer> {

    List<Repartidor> findByDisponible(Boolean disponible);
}