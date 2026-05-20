package cl.vincalia.cupones_service.controller;

import cl.vincalia.cupones_service.dto.CuponDTO;
import cl.vincalia.cupones_service.service.CuponService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/cupones")
@RequiredArgsConstructor
public class CuponController {

    private final CuponService service;

    @GetMapping
    public ResponseEntity<List<CuponDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuponDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<CuponDTO> obtenerPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(service.obtenerPorCodigo(codigo));
    }

    @PostMapping
    public ResponseEntity<CuponDTO> crear(@RequestBody CuponDTO dto) {
        return new ResponseEntity<>(service.crearCupon(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CuponDTO> actualizar(@PathVariable Long id, @RequestBody CuponDTO dto) {
        return ResponseEntity.ok(service.actualizarCupon(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarCupon(id);
        return ResponseEntity.noContent().build();
    }

    // REPORTES
    @GetMapping("/reportes/activos")
    public ResponseEntity<List<CuponDTO>> activos() {
        return ResponseEntity.ok(service.cuponesActivos());
    }

    @GetMapping("/reportes/vigentes")
    public ResponseEntity<List<CuponDTO>> vigentes() {
        return ResponseEntity.ok(service.cuponesVigentes());
    }

    @GetMapping("/reportes/expirados")
    public ResponseEntity<List<CuponDTO>> expirados() {
        return ResponseEntity.ok(service.cuponesExpirados());
    }
}