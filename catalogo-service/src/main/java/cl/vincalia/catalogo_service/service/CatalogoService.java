package cl.vincalia.catalogo_service.service;


import cl.vincalia.catalogo_service.dto.ProductoDTO;
import cl.vincalia.catalogo_service.dto.CategoriaDTO;
import cl.vincalia.catalogo_service.model.Producto;
import cl.vincalia.catalogo_service.model.Categoria;
import cl.vincalia.catalogo_service.repository.ProductoRepository;
import cl.vincalia.catalogo_service.repository.CategoriaRepository;
import cl.vincalia.catalogo_service.exception.RecursoNoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CatalogoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    private ProductoDTO convertir(Producto p) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setPrecio(p.getPrecio());
        if (p.getCategoria() != null) {
            dto.setCategoriaNombre(p.getCategoria().getNombre());
        }
        return dto;
    }

    private Producto convertir(ProductoDTO dto) {
        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        return p;
    }

    private CategoriaDTO convertir(Categoria c) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(c.getId());
        dto.setNombre(c.getNombre());
        return dto;
    }

    private Categoria convertir(CategoriaDTO dto) {
        Categoria c = new Categoria();
        c.setNombre(dto.getNombre());
        return c;
    }

    public List<ProductoDTO> listarProductos() {
        return productoRepository.findAll().stream().map(this::convertir).collect(Collectors.toList());
    }

    // nueva funcion
    public ProductoDTO obtenerProductoPorId(Long id) {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + id));
        return convertir(producto);
    }

        public ProductoDTO guardarProducto(ProductoDTO productoDTO) {
        Producto producto = convertir(productoDTO);
        return convertir(productoRepository.save(producto));
    }

    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }

    public List<CategoriaDTO> listarCategorias() {
        return categoriaRepository.findAll().stream().map(this::convertir).collect(Collectors.toList());
    }

    public CategoriaDTO guardarCategoria(CategoriaDTO categoriaDTO) {
        Categoria categoria = convertir(categoriaDTO);
        return convertir(categoriaRepository.save(categoria));
    }
}
