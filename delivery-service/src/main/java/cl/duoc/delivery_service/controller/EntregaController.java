package cl.duoc.delivery_service.controller;

import cl.duoc.delivery_service.dto.EntregaDTO;
import cl.duoc.delivery_service.model.Entrega;
import cl.duoc.delivery_service.model.Repartidor;
import cl.duoc.delivery_service.service.EntregaService;
import cl.duoc.delivery_service.service.RepartidorService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entregas")
public class EntregaController {

    private final EntregaService entregaService;
    private final RepartidorService repartidorService;

    public EntregaController(
            EntregaService entregaService,
            RepartidorService repartidorService) {

        this.entregaService = entregaService;
        this.repartidorService = repartidorService;
    }

    @GetMapping
    public List<Entrega> listar() {
        return entregaService.listar();
    }

    @GetMapping("/{id}")
    public Entrega buscar(@PathVariable Integer id) {
        return entregaService.buscar(id);
    }

    @GetMapping("/estado/{estado}")
    public List<Entrega> buscarEstado(@PathVariable String estado) {
        return entregaService.buscarPorEstado(estado);
    }

    @GetMapping("/direccion/{direccion}")
    public List<Entrega> buscarDireccion(@PathVariable String direccion) {
        return entregaService.buscarPorDireccion(direccion);
    }

    @PostMapping
    public Entrega guardar(@Valid @RequestBody EntregaDTO dto) {

        Repartidor repartidor =
                repartidorService.buscar(dto.getIdRepartidor());

        Entrega entrega = new Entrega();

        entrega.setIdPedido(dto.getIdPedido());
        entrega.setDireccionEntrega(dto.getDireccionEntrega());
        entrega.setEstadoEntrega(dto.getEstadoEntrega());
        entrega.setFechaSalida(dto.getFechaSalida());
        entrega.setFechaEntrega(dto.getFechaEntrega());
        entrega.setRepartidor(repartidor);

        return entregaService.guardar(entrega);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        entregaService.eliminar(id);
    }
}