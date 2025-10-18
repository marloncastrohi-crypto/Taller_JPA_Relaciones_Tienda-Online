package com.example.tienda.service;

import com.example.tienda.model.*;
import com.example.tienda.repository.*;
import com.example.tienda.exception.NotFoundException;
import com.example.tienda.exception.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepo;
    private final ProductoRepository productoRepo;
    private final ClienteRepository clienteRepo;

    public PedidoService(PedidoRepository pedidoRepo, ProductoRepository productoRepo, ClienteRepository clienteRepo){
        this.pedidoRepo = pedidoRepo; this.productoRepo = productoRepo; this.clienteRepo = clienteRepo;
    }

    @Transactional
    public Pedido crearPedido(Long clienteId, java.util.List<ItemPedido> items){
        Cliente cliente = clienteRepo.findById(clienteId).orElseThrow(() -> new NotFoundException("Cliente no encontrado"));
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);

        BigDecimal total = BigDecimal.ZERO;
        for (ItemPedido it : items){
            Producto p = productoRepo.findById(it.getProducto().getId()).orElseThrow(() -> new NotFoundException("Producto no encontrado: " + it.getProducto().getId()));
            if (p.getStock() < it.getCantidad()) throw new BusinessException("Stock insuficiente para producto " + p.getId());
            p.setStock(p.getStock() - it.getCantidad());
            productoRepo.save(p);

            it.setPrecioUnitario(p.getPrecio());
            pedido.addItem(it);
            total = total.add(p.getPrecio().multiply(new BigDecimal(it.getCantidad())));
        }
        pedido.setTotal(total);
        return pedidoRepo.save(pedido);
    }

    @Transactional(readOnly = true)
    public Pedido obtenerPedidoConItems(Long id){
        return pedidoRepo.findWithItemsById(id).orElseThrow(() -> new NotFoundException("Pedido no encontrado"));
    }

    @Transactional
    public Pedido cambiarEstado(Long id, String estado){
        Pedido p = pedidoRepo.findById(id).orElseThrow(() -> new NotFoundException("Pedido no encontrado"));
        p.setEstado(estado);
        return pedidoRepo.save(p);
    }
}
