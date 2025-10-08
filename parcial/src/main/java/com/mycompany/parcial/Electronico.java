package com.mycompany.parcial;

public class Electronico extends Producto {
    private int garantiaAnios;
    private String marca;

    public Electronico(String id, String nombre, double precio, int garantiaAnios, String marca) {
        super(id, nombre, precio);
        this.garantiaAnios = garantiaAnios;
        this.marca = marca;
    }

    public int getGarantiaAnios(){ return garantiaAnios; }
    public String getMarca(){ return marca; }

    @Override
    public String descripcion() {
        return super.descripcion() + " | Marca: " + marca + " | Garantía: " + garantiaAnios + " años";
    }
}
