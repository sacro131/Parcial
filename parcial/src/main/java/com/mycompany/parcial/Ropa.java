package com.mycompany.parcial;

public class Ropa extends Producto {
    private String talla;
    private String material;

    public Ropa(String id, String nombre, double precio, String talla, String material) {
        super(id, nombre, precio);
        this.talla = talla;
        this.material = material;
    }

    public String getTalla(){ return talla; }
    public String getMaterial(){ return material; }

    @Override
    public String descripcion() {
        return super.descripcion() + " | Talla: " + talla + " | Material: " + material;
    }
}
