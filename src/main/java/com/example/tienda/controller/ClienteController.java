package com.example.tienda.controller;

import com.example.tienda.dto.ClienteDTO;
import com.example.tienda.model.Cliente;
import com.example.tienda.model.Direccion;
import com.example.tienda.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService service;
    public ClienteController(ClienteService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<ClienteDTO> crear(@Valid @RequestBody ClienteDTO payload){
        Cliente c = new Cliente(payload.nombre, payload.email);
        if (payload.direccion != null){
            c.setDireccion(payload.direccion);
        }
        Cliente saved = service.crearClienteConDireccion(c, c.getDireccion());
        ClienteDTO out = new ClienteDTO();
        out.id = saved.getId();
        out.nombre = saved.getNombre();
        out.email = saved.getEmail();
        out.direccion = saved.getDireccion();
        return ResponseEntity.ok(out);
    }
}
