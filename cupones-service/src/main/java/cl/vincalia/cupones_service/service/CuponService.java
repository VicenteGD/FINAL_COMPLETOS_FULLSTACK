package cl.vincalia.cupones_service.service;

import cl.vincalia.cupones_service.dto.CuponDTO;
import cl.vincalia.cupones_service.model.Cupon;
import cl.vincalia.cupones_service.exception.RecursoNoEncontradoException;
import cl.vincalia.cupones_service.repository.CuponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister; // (O la que use tu ResourceNotFoundException)
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CuponService {

    private final CuponRepository cuponRepository;

    private CuponDTO toDTO(Cupon c) {
        CuponDTO dto = new CuponDTO();
        dto.setId(c.getId());
        dto.setCodigo(c.getCodigo());
        dto.setDescripcion(c.getDescripcion());
        dto.setPorcentajeDescuento(c.getPorcentajeDescuento());
        dto.setMontoFijoDescuento(c.getMontoFijoDescuento());
        dto.setFechaExpiracion(c.getFechaExpiracion());
        dto.setActivo(c.getActivo());
        dto.setUsoMaximo(c.getUsoMaximo());
        return dto;
    }

    public List<CuponDTO> listarTodos() {
        return cuponRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CuponDTO obtenerPorId(Long id) {
        return cuponRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cupón no encontrado con id: " + id));
    }

    public CuponDTO obtenerPorCodigo(String codigo) {
        return cuponRepository.findByCodigo(codigo)
                .map(this::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cupón no encontrado con código: " + codigo));
    }

    @Transactional
    public CuponDTO crearCupon(CuponDTO dto) {
        Cupon cupon = new Cupon();
        cupon.setCodigo(dto.getCodigo());
        cupon.setDescripcion(dto.getDescripcion());
        cupon.setPorcentajeDescuento(dto.getPorcentajeDescuento());
        cupon.setMontoFijoDescuento(dto.getMontoFijoDescuento());
        cupon.setFechaExpiracion(dto.getFechaExpiracion());
        cupon.setActivo(dto.getActivo() != null ? dto.getActivo() : true);
        cupon.setUsoMaximo(dto.getUsoMaximo());
        return toDTO(cuponRepository.save(cupon));
    }

    @Transactional
    public CuponDTO actualizarCupon(Long id, CuponDTO dto) {
        Cupon cupon = cuponRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cupón no encontrado con id: " + id));
        cupon.setCodigo(dto.getCodigo());
        cupon.setDescripcion(dto.getDescripcion());
        cupon.setPorcentajeDescuento(dto.getPorcentajeDescuento());
        cupon.setMontoFijoDescuento(dto.getMontoFijoDescuento());
        cupon.setFechaExpiracion(dto.getFechaExpiracion());
        cupon.setActivo(dto.getActivo());
        cupon.setUsoMaximo(dto.getUsoMaximo());
        return toDTO(cuponRepository.save(cupon));
    }

    @Transactional
    public void eliminarCupon(Long id) {
        if (!cuponRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Cupón no encontrado con id: " + id);
        }
        cuponRepository.deleteById(id);
    }

    // REPORTES
    public List<CuponDTO> cuponesActivos() {
        return cuponRepository.findByActivoTrue().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<CuponDTO> cuponesVigentes() {
        return cuponRepository.findByActivoTrueAndFechaExpiracionAfter(LocalDate.now()).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<CuponDTO> cuponesExpirados() {
        return cuponRepository.findByFechaExpiracionBefore(LocalDate.now()).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
