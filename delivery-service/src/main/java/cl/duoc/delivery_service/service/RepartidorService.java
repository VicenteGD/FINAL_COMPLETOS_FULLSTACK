package cl.duoc.delivery_service.service;

import cl.duoc.delivery_service.exception.ResourceNotFoundException;
import cl.duoc.delivery_service.model.Repartidor;
import cl.duoc.delivery_service.repository.RepartidorRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepartidorService {

    private final RepartidorRepository repository;

    public RepartidorService(RepartidorRepository repository) {
        this.repository = repository;
    }

    public List<Repartidor> listar() {
        return repository.findAll();
    }

    public Repartidor guardar(Repartidor repartidor) {
        return repository.save(repartidor);
    }

    public Repartidor buscar(Integer id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Repartidor no encontrado"));
    }

    public List<Repartidor> disponibles() {
        return repository.findByDisponible(true);
    }
}