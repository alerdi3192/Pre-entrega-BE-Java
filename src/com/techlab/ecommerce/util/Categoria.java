package com.techlab.ecommerce.util;

public enum Categoria {
    COMESTIBLE("Comestibles"),
    BEBIDA("Bebidas"),
    LIMPIEZA("Limpieza"),
    REFRIGERADO("Refrigerados");

    private String descripcion;

    Categoria(String descripcion) {
        this.descripcion = descripcion;

    }

    public String getDescripcion() {
        return descripcion;
    }
    
}
