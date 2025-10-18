package com.example.tienda.controller;

import com.example.tienda.dto.ItemPedidoDTO;
import com.example.tienda.dto.PedidoDTO;
import com.example.tienda.model.ItemPedido;
import com.example.tienda.model.Pedido;
import com.example.tienda.model.Producto;
import com.example.tienda.service.PedidoService;
import com.example.tienda.repository.ProductoRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes/{clienteId}/pedidos")
public class PedidoController {
    private final PedidoService service;
    private final ProductoRepository productoRepo;
    public PedidoController(PedidoService service, ProductoRepository productoRepo){ this.service = service; this.productoRepo = productoRepo; }

    @PostMapping
    public ResponseEntity<PedidoDTO> crear(@PathVariable Long clienteId, @Valid @RequestBody List<@Valid ItemPedidoDTO> itemsDto){
        List<ItemPedido> items = itemsDto.stream().map(d -> {
            Producto prod = productoRepo.findById(d.productoId).orElseThrow(() -> new RuntimeException("Producto no encontrado: " + d.productoId));
            ItemPedido it = new ItemPedido();
            it.setProducto(prod);
            it.setCantidad(d.cantidad);
            return it;
        }).collect(Collectors.toList());

        Pedido p = service.crearPedido(clienteId, items);
        return ResponseEntity.ok(toDto(p));
    }

    @GetMapping("/../pedidos/{id}")
    public ResponseEntity<PedidoDTO> obtenerPedido(@PathVariable Long clienteId, @PathVariable("id") Long id){
        Pedido p = service.obtenerPedidoConItems(id);
        return ResponseEntity.ok(toDto(p));
    }

    @PutMapping("/../pedidos/{id}/estado")
    public ResponseEntity<PedidoDTO> cambiarEstado(@PathVariable Long clienteId, @PathVariable("id") Long id, @RequestParam String valor){
        Pedido p = service.cambiarEstado(id, valor);
        return ResponseEntity.ok(toDto(p));
    }

    private PedidoDTO toDto(Pedido p){
        PedidoDTO dto = new PedidoDTO();
        dto.id = p.getId();
        dto.fecha = p.getFecha();
        dto.estado = p.getEstado();
        dto.total = p.getTotal();
        dto.items = p.getItems().stream().map(it -> {
            com.example.tienda.dto.ItemPedidoDTO d = new com.example.tienda.dto.ItemPedidoDTO();
            d.productoId = it.getProducto().getId();
            d.cantidad = it.getCantidad();
            return d;
        }).collect(Collectors.toList());
        return dto;
    }
}
