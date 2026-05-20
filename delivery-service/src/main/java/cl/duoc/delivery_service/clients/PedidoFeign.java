package cl.duoc.delivery_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pedidos-service")
public interface PedidoFeign{

    @GetMapping("/pedidos/{id}")
    String obtenerPedido(@PathVariable Integer id);
}