package com.mycompany.parcial;

public class Producto {
    protected String id;
    protected String nombre;
    protected double precio;

    public Producto(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getId(){ return id; }
    public String getNombre(){ return nombre; }
    public double getPrecio(){ return precio; }

    public void setId(String id){ this.id = id; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public void setPrecio(double precio){ this.precio = precio; }

    public String descripcion() {
        java.text.NumberFormat nf = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("es","CO"));
        return "ID: " + getId() + " | " + getNombre() + " | Precio: " + nf.format(getPrecio());
    }
}
