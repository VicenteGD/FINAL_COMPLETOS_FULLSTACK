package cl.vincalia.proveedores_service.controller;

import cl.vincalia.proveedores_service.dto.InsumoDTO;
import cl.vincalia.proveedores_service.dto.ProveedorDTO;
import cl.vincalia.proveedores_service.service.ProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
@RequiredArgsConstructor
public class ProveedorController {

    private final ProveedorService service;

    // ========== PROVEEDORES ==========
    @GetMapping
    public ResponseEntity<List<ProveedorDTO>> listar() {
        return ResponseEntity.ok(service.listarProveedores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerProveedor(id));
    }

    @GetMapping("/rut/{rut}")
    public ResponseEntity<ProveedorDTO> obtenerPorRut(@PathVariable String rut) {
        return ResponseEntity.ok(service.obtenerProveedorPorRut(rut));
    }

    @PostMapping
    public ResponseEntity<ProveedorDTO> crear(@RequestBody ProveedorDTO dto) {
        return new ResponseEntity<>(service.crearProveedor(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorDTO> actualizar(@PathVariable Long id, @RequestBody ProveedorDTO dto) {
        return ResponseEntity.ok(service.actualizarProveedor(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarProveedor(id);
        return ResponseEntity.noContent().build();
    }

    // ========== INSUMOS ==========
    @GetMapping("/insumos")
    public ResponseEntity<List<InsumoDTO>> listarInsumos() {
        return ResponseEntity.ok(service.listarInsumos());
    }

    @GetMapping("/{proveedorId}/insumos")
    public ResponseEntity<List<InsumoDTO>> listarInsumosPorProveedor(@PathVariable Long proveedorId) {
        return ResponseEntity.ok(service.listarInsumosPorProveedor(proveedorId));
    }

    @PostMapping("/insumos")
    public ResponseEntity<InsumoDTO> crearInsumo(@RequestBody InsumoDTO dto) {
        return new ResponseEntity<>(service.crearInsumo(dto), HttpStatus.CREATED);
    }

    @DeleteMapping("/insumos/{id}")
    public ResponseEntity<Void> eliminarInsumo(@PathVariable Long id) {
        service.eliminarInsumo(id);
        return ResponseEntity.noContent().build();
    }

    // ========== REPORTES ==========
    @GetMapping("/reportes/activos")
    public ResponseEntity<List<ProveedorDTO>> proveedoresActivos() {
        return ResponseEntity.ok(service.proveedoresActivos());
    }

    @GetMapping("/reportes/insumos/categoria/{categoria}")
    public ResponseEntity<List<InsumoDTO>> insumosPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(service.insumosPorCategoria(categoria));
    }
}

