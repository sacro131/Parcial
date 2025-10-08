package com.mycompany.parcial;

public class Bebida extends Producto {
    private boolean conAzucar;

    public Bebida(String id, String nombre, double precio, boolean conAzucar) {
        super(id, nombre, precio);
        this.conAzucar = conAzucar;
    }

    public boolean isConAzucar(){ return conAzucar; }

    @Override
    public String descripcion() {
        java.text.NumberFormat nf = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("es","CO"));
        return "ID: " + getId() + " | " + getNombre() + " | Precio: " + nf.format(getPrecio()) +
               " | " + (conAzucar? "Contiene azúcar":"Sin azúcar");
    }
}
