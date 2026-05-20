package cl.carrito.usuarios_service.service;


import cl.carrito.usuarios_service.dto.ClienteDTO;
import cl.carrito.usuarios_service.exception.RecursoNoEncontradoException;
import cl.carrito.usuarios_service.model.Cliente;
import cl.carrito.usuarios_service.model.Usuario;
import cl.carrito.usuarios_service.repository.ClienteRepository;
import cl.carrito.usuarios_service.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;

    private ClienteDTO toDTO(Cliente c) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(c.getId());
        dto.setRut(c.getRut());
        dto.setNombre(c.getNombre());
        dto.setTelefono(c.getTelefono());
        dto.setDireccion(c.getDireccion());
        if (c.getUsuario() != null) {
            dto.setEmail(c.getUsuario().getEmail());
        }
        return dto;
    }

    public List<ClienteDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ClienteDTO obtenerPorRut(String rut) {
        return clienteRepository.findByRut(rut)
                .map(this::toDTO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con rut: " + rut));
    }

    public ClienteDTO crear(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setRut(dto.getRut());
        cliente.setNombre(dto.getNombre());
        cliente.setTelefono(dto.getTelefono());
        cliente.setDireccion(dto.getDireccion());

        if (dto.getEmail() != null) {
            Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                    .orElseGet(() -> {
                        Usuario nuevo = new Usuario();
                        nuevo.setEmail(dto.getEmail());
                        nuevo.setPassword("temp123");
                        nuevo.setRol("CLIENTE");
                        nuevo.setActivo(true);
                        return usuarioRepository.save(nuevo);
                    });
            cliente.setUsuario(usuario);
        }

        return toDTO(clienteRepository.save(cliente));
    }

    public void eliminar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Cliente no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }
}