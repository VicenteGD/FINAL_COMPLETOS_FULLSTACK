package cl.vincalia.proveedores_service.repository;

import cl.vincalia.proveedores_service.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InsumoRepository extends JpaRepository<Insumo, Long> {
    List<Insumo> findByProveedorId(Long proveedorId);
    List<Insumo> findByCategoria(String categoria);
}