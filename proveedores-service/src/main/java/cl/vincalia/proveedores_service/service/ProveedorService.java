package cl.vincalia.proveedores_service.service;

import cl.vincalia.proveedores_service.dto.InsumoDTO;
import cl.vincalia.proveedores_service.dto.ProveedorDTO;
import cl.vincalia.proveedores_service.model.Insumo;
import cl.vincalia.proveedores_service.model.Proveedor;
import cl.vincalia.proveedores_service.exception.RecursoNoEncontradoException;
import cl.vincalia.proveedores_service.repository.InsumoRepository;
import cl.vincalia.proveedores_service.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final InsumoRepository insumoRepository;

    // ========== MAPEOS PRIVADOS ==========
    private ProveedorDTO toDTO(Proveedor p) {
        ProveedorDTO dto = new ProveedorDTO();
        dto.setId(p.getId());
        dto.setRut(p.getRut());
        dto.setNombre(p.getNombre());
        dto.setContacto(p.getContacto());
        dto.setTelefono(p.getTelefono());
        dto.setEmail(p.getEmail());
        dto.setDireccion(p.getDireccion());
        dto.setActivo(p.getActivo());
        if (p.getInsumos() != null) {
            dto.setInsumos(p.getInsumos().stream().map(this::toDTO).collect(Collectors.toList()));
        }
        return dto;
    }

    private InsumoDTO toDTO(Insumo i) {
        InsumoDTO dto = new InsumoDTO();
        dto.setId(i.getId());
        dto.setNombre(i.getNombre());
        dto.setCategoria(i.getCategoria());
        dto.setUnidadMedida(i.getUnidadMedida());
        dto.setPrecioUnitario(i.getPrecioUnitario());
        if (i.getProveedor() != null) {
            dto.setProveedorId(i.getProveedor().getId());
        }
        return dto;
    }

    // ========== PROVEEDORES ==========
    public List<ProveedorDTO> listarProveedores() {
        return proveedorRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProveedorDTO obtenerProveedor(Long id) {
        return proveedorRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proveedor no encontrado con id: " + id));
    }

    public ProveedorDTO obtenerProveedorPorRut(String rut) {
        return proveedorRepository.findByRut(rut)
                .map(this::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proveedor no encontrado con rut: " + rut));
    }

    @Transactional
    public ProveedorDTO crearProveedor(ProveedorDTO dto) {
        Proveedor proveedor = new Proveedor();
        proveedor.setRut(dto.getRut());
        proveedor.setNombre(dto.getNombre());
        proveedor.setContacto(dto.getContacto());
        proveedor.setTelefono(dto.getTelefono());
        proveedor.setEmail(dto.getEmail());
        proveedor.setDireccion(dto.getDireccion());
        proveedor.setActivo(dto.getActivo() != null ? dto.getActivo() : true);
        return toDTO(proveedorRepository.save(proveedor));
    }

    @Transactional
    public ProveedorDTO actualizarProveedor(Long id, ProveedorDTO dto) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proveedor no encontrado con id: " + id));
        proveedor.setRut(dto.getRut());
        proveedor.setNombre(dto.getNombre());
        proveedor.setContacto(dto.getContacto());
        proveedor.setTelefono(dto.getTelefono());
        proveedor.setEmail(dto.getEmail());
        proveedor.setDireccion(dto.getDireccion());
        proveedor.setActivo(dto.getActivo());
        return toDTO(proveedorRepository.save(proveedor));
    }

    @Transactional
    public void eliminarProveedor(Long id) {
        if (!proveedorRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Proveedor no encontrado con id: " + id);
        }
        proveedorRepository.deleteById(id);
    }

    // ========== INSUMOS ==========
    public List<InsumoDTO> listarInsumos() {
        return insumoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<InsumoDTO> listarInsumosPorProveedor(Long proveedorId) {
        return insumoRepository.findByProveedorId(proveedorId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public InsumoDTO crearInsumo(InsumoDTO dto) {
        Proveedor proveedor = proveedorRepository.findById(dto.getProveedorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Proveedor no encontrado con id: " + dto.getProveedorId()));
        Insumo insumo = new Insumo();
        insumo.setNombre(dto.getNombre());
        insumo.setCategoria(dto.getCategoria());
        insumo.setUnidadMedida(dto.getUnidadMedida());
        insumo.setPrecioUnitario(dto.getPrecioUnitario());
        insumo.setProveedor(proveedor);
        return toDTO(insumoRepository.save(insumo));
    }

    @Transactional
    public void eliminarInsumo(Long id) {
        if (!insumoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Insumo no encontrado con id: " + id);
        }
        insumoRepository.deleteById(id);
    }

    // ========== REPORTES ==========
    public List<ProveedorDTO> proveedoresActivos() {
        return proveedorRepository.findByActivoTrue().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<InsumoDTO> insumosPorCategoria(String categoria) {
        return insumoRepository.findByCategoria(categoria).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}