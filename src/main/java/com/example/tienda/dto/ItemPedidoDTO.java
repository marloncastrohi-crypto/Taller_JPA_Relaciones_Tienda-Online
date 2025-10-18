package com.example.tienda.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ItemPedidoDTO {
    @NotNull
    public Long productoId;

    @Min(1)
    public Integer cantidad;
}
