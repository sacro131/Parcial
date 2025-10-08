package com.mycompany.parcial;

public class Medicamento extends Producto {
    private String dosis;

    public Medicamento(String id, String nombre, double precio, String dosis) {
        super(id, nombre, precio);
        this.dosis = dosis;
    }

    public String getDosis(){ return dosis; }
    public void setDosis(String d){ this.dosis = d; }

    @Override
    public String descripcion() {
        return super.descripcion() + " | Dosis: " + (dosis == null ? "" : dosis);
    }
}
