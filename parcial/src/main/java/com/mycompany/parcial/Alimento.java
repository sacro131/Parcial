package com.mycompany.parcial;

public class Alimento extends Producto {
    private String fechaVencimiento;
    private boolean refrigerado;

    public Alimento(String id, String nombre, double precio, String fechaVencimiento, boolean refrigerado) {
        super(id, nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
        this.refrigerado = refrigerado;
    }

    public String getFechaVencimiento(){ return fechaVencimiento; }
    public boolean isRefrigerado(){ return refrigerado; }

    @Override
    public String descripcion() {
        return super.descripcion() + " | Vence: " + fechaVencimiento + " | " + (refrigerado? "Refrigerado":"No refrigerado");
    }
}
