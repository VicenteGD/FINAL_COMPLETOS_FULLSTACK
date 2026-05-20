package cl.duoc.delivery_service.service;

import cl.duoc.delivery_service.exception.ResourceNotFoundException;
import cl.duoc.delivery_service.model.Entrega;
import cl.duoc.delivery_service.repository.EntregaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntregaService {

    private final EntregaRepository repository;

    public EntregaService(EntregaRepository repository) {
        this.repository = repository;
    }

    public List<Entrega> listar() {
        return repository.findAll();
    }

    public Entrega guardar(Entrega entrega) {
        return repository.save(entrega);
    }

    public Entrega buscar(Integer id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Entrega no encontrada"));
    }

    public List<Entrega> buscarPorEstado(String estado) {
        return repository.findByEstadoEntrega(estado);
    }

    public List<Entrega> buscarPorDireccion(String direccion) {
        return repository.findByDireccionEntregaContaining(direccion);
    }

    public void eliminar(Integer id) {

        Entrega entrega = buscar(id);

        repository.delete(entrega);
    }
}