package cl.vincalia.catalogo_service.repository;

import cl.vincalia.catalogo_service.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}