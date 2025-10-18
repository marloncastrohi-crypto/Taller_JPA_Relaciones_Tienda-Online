package com.example.tienda.controller;

import com.example.tienda.dto.ProductoDTO;
import com.example.tienda.model.Producto;
import com.example.tienda.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<ProductoDTO> crear(@RequestBody ProductoDTO payload){
        Producto p = service.crearProducto(payload.getNombre(), payload.getPrecio(), payload.getStock());
        ProductoDTO out = toDto(p);
        return ResponseEntity.ok(out);
    }

    @PostMapping("/{id}/categorias")
    public ResponseEntity<ProductoDTO> asignarCategoria(@PathVariable Long id, @RequestParam String nombre){
        Producto p = service.asignarCategoria(id, nombre);
        return ResponseEntity.ok(toDto(p));
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listarPorCategoria(@RequestParam(required = false) String categoria,
                                                               @RequestParam(defaultValue = "0") int page,
                                                               @RequestParam(defaultValue = "10") int size){
        if (categoria == null) {
            List<ProductoDTO> list = service.findAll(page, size).stream().map(this::toDto).collect(Collectors.toList());
            return ResponseEntity.ok(list);
        } else {
            List<ProductoDTO> list = service.findByCategoria(categoria).stream().map(this::toDto).collect(Collectors.toList());
            return ResponseEntity.ok(list);
        }
    }

    private ProductoDTO toDto(Producto p){
        ProductoDTO dto = new ProductoDTO();
        dto.id = p.getId();
        dto.nombre = p.getNombre();
        dto.precio = p.getPrecio();
        dto.stock = p.getStock();
        return dto;
    }
}
