package cl.duoc.delivery_service.controller;

import cl.duoc.delivery_service.dto.RepartidorDTO;
import cl.duoc.delivery_service.model.Repartidor;
import cl.duoc.delivery_service.service.RepartidorService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/repartidores")
public class RepartidorController {

    private final RepartidorService service;

    public RepartidorController(RepartidorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Repartidor> listar() {
        return service.listar();
    }

    @GetMapping("/disponibles")
    public List<Repartidor> disponibles() {
        return service.disponibles();
    }

    @PostMapping
    public Repartidor guardar(@Valid @RequestBody RepartidorDTO dto) {

        Repartidor repartidor = new Repartidor();

        repartidor.setNombre(dto.getNombre());
        repartidor.setTelefono(dto.getTelefono());
        repartidor.setPatenteVehiculo(dto.getPatenteVehiculo());
        repartidor.setDisponible(dto.getDisponible());

        return service.guardar(repartidor);
    }
}