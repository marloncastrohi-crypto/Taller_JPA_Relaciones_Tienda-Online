package com.example.tienda.dto;

import com.example.tienda.model.Direccion;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ClienteDTO {
    public Long id;

    @NotBlank
    public String nombre;

    @NotBlank @Email
    public String email;

    @NotNull
    public Direccion direccion;
}
