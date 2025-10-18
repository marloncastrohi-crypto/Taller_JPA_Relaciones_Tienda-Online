package com.example.tienda;

import com.example.tienda.model.*;
import com.example.tienda.repository.*;
import com.example.tienda.service.PedidoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class PedidoServiceIntegrationTest {

    @Autowired
    ProductoRepository productoRepo;

    @Autowired
    ClienteRepository clienteRepo;

    @Autowired
    PedidoService pedidoService;

    @Autowired
    ItemPedidoRepository itemRepo;

    @BeforeEach
    void setup(){
        productoRepo.deleteAll();
        clienteRepo.deleteAll();

        Producto p1 = new Producto("Prod A", new BigDecimal("10.00"), 5);
        Producto p2 = new Producto("Prod B", new BigDecimal("20.00"), 3);
        productoRepo.saveAll(List.of(p1,p2));

        Cliente c = new Cliente("Cliente Test","test@example.com");
        clienteRepo.save(c);
    }

    @Test
    void crearPedido_decrementa_stock_y_calcula_total() {
        Producto p1 = productoRepo.findByNombre("Prod A").get(0);
        Producto p2 = productoRepo.findByNombre("Prod B").get(0);
        Cliente c = clienteRepo.findByEmail("test@example.com").get();

        ItemPedido it1 = new ItemPedido();
        it1.setProducto(p1); it1.setCantidad(2);

        ItemPedido it2 = new ItemPedido();
        it2.setProducto(p2); it2.setCantidad(1);

        Pedido pedido = pedidoService.crearPedido(c.getId(), List.of(it1, it2));
        assertNotNull(pedido.getId());
        assertEquals(new BigDecimal("40.00"), pedido.getTotal()); // 2*10 + 1*20

        Producto p1After = productoRepo.findById(p1.getId()).get();
        Producto p2After = productoRepo.findById(p2.getId()).get();
        assertEquals(3, p1After.getStock()); // 5 - 2
        assertEquals(2, p2After.getStock()); // 3 - 1
    }

    @Test
    void crearPedido_con_producto_repetido_falla_due_to_unique_constraint() {
        Producto p1 = productoRepo.findByNombre("Prod A").get(0);
        Cliente c = clienteRepo.findByEmail("test@example.com").get();

        ItemPedido it1 = new ItemPedido(); it1.setProducto(p1); it1.setCantidad(1);
        ItemPedido it2 = new ItemPedido(); it2.setProducto(p1); it2.setCantidad(1);

        Exception ex = assertThrows(Exception.class, () -> {
            pedidoService.crearPedido(c.getId(), List.of(it1, it2));
        });
        String msg = ex.getMessage();
        assertTrue(msg != null && (msg.contains("constraint") || msg.contains("uk_pedido_producto") || msg.contains("unique")));
    }
}
