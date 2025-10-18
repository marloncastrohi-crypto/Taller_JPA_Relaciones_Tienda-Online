package com.example.tienda.service;

import com.example.tienda.model.Categoria;
import com.example.tienda.model.Producto;
import com.example.tienda.repository.CategoriaRepository;
import com.example.tienda.repository.ProductoRepository;
import com.example.tienda.exception.NotFoundException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;

    public ProductoService(ProductoRepository productoRepo, CategoriaRepository categoriaRepo){
        this.productoRepo = productoRepo; this.categoriaRepo = categoriaRepo;
    }

    @Transactional
    public Producto crearProducto(String nombre, BigDecimal precio, Integer stock){
        Producto p = new Producto(nombre, precio, stock);
        return productoRepo.save(p);
    }

    @Transactional
    public Producto asignarCategoria(Long productoId, String nombreCategoria){
        Producto p = productoRepo.findById(productoId).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        Categoria cat = categoriaRepo.findByNombre(nombreCategoria).orElseGet(() -> categoriaRepo.save(new Categoria(nombreCategoria)));
        p.addCategoria(cat);
        return productoRepo.save(p);
    }

    @Transactional(readOnly = true)
    public List<Producto> findByCategoria(String nombre){
        return productoRepo.findByCategoriasNombre(nombre);
    }

    @Transactional(readOnly = true)
    public List<Producto> findAll(int page, int size){
        return productoRepo.findAll(PageRequest.of(page, size)).getContent();
    }
}
