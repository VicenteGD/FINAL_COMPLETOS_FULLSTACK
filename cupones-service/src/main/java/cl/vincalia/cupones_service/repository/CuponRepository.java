package cl.vincalia.cupones_service.repository;

import cl.vincalia.cupones_service.model.Cupon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CuponRepository extends JpaRepository<Cupon, Long> {

    Optional<Cupon> findByCodigo(String codigo);

    List<Cupon> findByActivoTrue();

    List<Cupon> findByFechaExpiracionBefore(LocalDate fecha);

    List<Cupon> findByActivoTrueAndFechaExpiracionAfter(LocalDate fecha);
}

