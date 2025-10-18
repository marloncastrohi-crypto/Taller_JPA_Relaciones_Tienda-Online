package com.example.tienda.dto;

import java.math.BigDecimal;

public class ProductoDTO {
    public Long id;
    public String nombre;
    public BigDecimal precio;
    public Integer stock;

    public Long getId(){ return id; }
    public String getNombre(){ return nombre; }
    public BigDecimal getPrecio(){ return precio; }
    public Integer getStock(){ return stock; }
}
