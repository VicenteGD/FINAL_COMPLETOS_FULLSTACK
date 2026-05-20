package cl.carrito.usuarios_service.repository;

import cl.carrito.usuarios_service.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByRut(String rut);

    Optional<Cliente> findByUsuarioId(Long usuarioId);
}