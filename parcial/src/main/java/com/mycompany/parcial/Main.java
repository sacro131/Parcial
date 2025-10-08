package com.mycompany.parcial;

import javax.swing.JOptionPane;

public class Main {

   
    public static Alimento[] alimentos = new Alimento[5];
    public static Electronico[] electronicos = new Electronico[5];
    public static Ropa[] ropas = new Ropa[5];
    public static Medicamento[] medicamentos = new Medicamento[5];
    public static Bebida[] bebidas = new Bebida[5];

    public static int contAl = 0, contEl = 0, contRo = 0, contMe = 0, contBe = 0;

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new MainFrame());
    }

    public static void agregarAlimento() {
        try {
            if (contAl >= alimentos.length) {
                JOptionPane.showMessageDialog(null, "Capacidad máxima de alimentos alcanzada.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String id = JOptionPane.showInputDialog("ID del alimento:");
            if (id == null) return;
            id = id.trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.", "Error", JOptionPane.WARNING_MESSAGE); return; }
            if (idExistsAlimento(id)) { JOptionPane.showMessageDialog(null, "El ID ya existe en Alimentos.", "Error", JOptionPane.WARNING_MESSAGE); return; }

            String nombre = JOptionPane.showInputDialog("Nombre del alimento:");
            if (nombre == null) return;
            nombre = nombre.trim();
            if (nombre.isEmpty()) { JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.", "Error", JOptionPane.WARNING_MESSAGE); return; }

            String precioStr = JOptionPane.showInputDialog("Precio ej. 12.000):");
            if (precioStr == null) return;
            double precio = Double.parseDouble(precioStr.replace(".", "").replace(",", ".").trim());

            String fecha = JOptionPane.showInputDialog("Fecha de vencimiento (dia/mes/año):");
            if (fecha == null) return;
            fecha = fecha.trim();

            int r = JOptionPane.showConfirmDialog(null, "¿Refrigerado?", "Refrigerado", JOptionPane.YES_NO_OPTION);
            boolean refrig = (r == JOptionPane.YES_OPTION);

            alimentos[contAl++] = new Alimento(id, nombre, precio, fecha, refrig);
            JOptionPane.showMessageDialog(null, "Alimento registrado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Precio inválido.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void agregarElectronico() {
        try {
            if (contEl >= electronicos.length) {
                JOptionPane.showMessageDialog(null, "Capacidad máxima de electrónicos alcanzada.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String id = JOptionPane.showInputDialog("ID del electrónico:");
            if (id == null) return;
            id = id.trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.", "Error", JOptionPane.WARNING_MESSAGE); return; }
            if (idExistsElectronico(id)) { JOptionPane.showMessageDialog(null, "El ID ya existe en Electrónicos.", "Error", JOptionPane.WARNING_MESSAGE); return; }

            String nombre = JOptionPane.showInputDialog("Nombre del electrónico:");
            if (nombre == null) return;
            nombre = nombre.trim();

            String precioStr = JOptionPane.showInputDialog("Precio ej. 199.999):");
            if (precioStr == null) return;
            double precio = Double.parseDouble(precioStr.replace(".", "").replace(",", ".").trim());

            String garantiaStr = JOptionPane.showInputDialog("Garantía (años):");
            if (garantiaStr == null) return;
            int garantia = Integer.parseInt(garantiaStr.trim());

            String marca = JOptionPane.showInputDialog("Marca:");
            if (marca == null) marca = "";

            electronicos[contEl++] = new Electronico(id, nombre, precio, garantia, marca);
            JOptionPane.showMessageDialog(null, "Electrónico registrado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Precio o garantía inválidos.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void agregarRopa() {
        try {
            if (contRo >= ropas.length) {
                JOptionPane.showMessageDialog(null, "Capacidad máxima de ropa alcanzada.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String id = JOptionPane.showInputDialog("ID de la prenda:");
            if (id == null) return;
            id = id.trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.", "Error", JOptionPane.WARNING_MESSAGE); return; }
            if (idExistsRopa(id)) { JOptionPane.showMessageDialog(null, "El ID ya existe en Ropa.", "Error", JOptionPane.WARNING_MESSAGE); return; }

            String nombre = JOptionPane.showInputDialog("Nombre de la prenda:");
            if (nombre == null) return;
            nombre = nombre.trim();

            String precioStr = JOptionPane.showInputDialog("Precio ej. 49.900):");
            if (precioStr == null) return;
            double precio = Double.parseDouble(precioStr.replace(".", "").replace(",", ".").trim());

            String talla = JOptionPane.showInputDialog("Talla:");
            if (talla == null) return;
            talla = talla.trim();

            String material = JOptionPane.showInputDialog("Material:");
            if (material == null) material = "";

            ropas[contRo++] = new Ropa(id, nombre, precio, talla, material);
            JOptionPane.showMessageDialog(null, "Ropa registrada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Precio inválido.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void agregarMedicamento() {
        try {
            if (contMe >= medicamentos.length) {
                JOptionPane.showMessageDialog(null, "Capacidad máxima de medicamentos alcanzada.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String id = JOptionPane.showInputDialog("ID del medicamento:");
            if (id == null) return;
            id = id.trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.", "Error", JOptionPane.WARNING_MESSAGE); return; }
            if (idExistsMedicamento(id)) { JOptionPane.showMessageDialog(null, "El ID ya existe en Medicamentos.", "Error", JOptionPane.WARNING_MESSAGE); return; }

            String nombre = JOptionPane.showInputDialog("Nombre del medicamento:");
            if (nombre == null) return;
            nombre = nombre.trim();

            String precioStr = JOptionPane.showInputDialog("Precio ej. 15.000):");
            if (precioStr == null) return;
            double precio = Double.parseDouble(precioStr.replace(".", "").replace(",", ".").trim());

            String dosis = JOptionPane.showInputDialog("Dosis recomendada:");
            if (dosis == null) return;
            dosis = dosis.trim();

            medicamentos[contMe++] = new Medicamento(id, nombre, precio, dosis);
            JOptionPane.showMessageDialog(null, "Medicamento registrado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Precio inválido.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void agregarBebida() {
        try {
            if (contBe >= bebidas.length) {
                JOptionPane.showMessageDialog(null, "Capacidad máxima de bebidas alcanzada.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String id = JOptionPane.showInputDialog("ID de la bebida:");
            if (id == null) return;
            id = id.trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.", "Error", JOptionPane.WARNING_MESSAGE); return; }
            if (idExistsBebida(id)) { JOptionPane.showMessageDialog(null, "El ID ya existe en Bebidas.", "Error", JOptionPane.WARNING_MESSAGE); return; }

            String nombre = JOptionPane.showInputDialog("Nombre de la bebida:");
            if (nombre == null) return;
            nombre = nombre.trim();

            String precioStr = JOptionPane.showInputDialog("Precio ej. 5.000):");
            if (precioStr == null) return;
            double precio = Double.parseDouble(precioStr.replace(".", "").replace(",", ".").trim());

            int resp = JOptionPane.showConfirmDialog(null, "¿La bebida contiene azúcar?", "Azúcar", JOptionPane.YES_NO_OPTION);
            boolean conAzucar = (resp == JOptionPane.YES_OPTION);

            bebidas[contBe++] = new Bebida(id, nombre, precio, conAzucar);
            JOptionPane.showMessageDialog(null, "Bebida registrada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Precio inválido.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static String mostrarTodoString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ALIMENTOS ===\n");
        if (contAl == 0) sb.append("(Sin registros)\n"); else for (int i = 0; i < contAl; i++) sb.append(alimentos[i].descripcion()).append("\n");

        sb.append("\n=== ELECTRÓNICOS ===\n");
        if (contEl == 0) sb.append("(Sin registros)\n"); else for (int i = 0; i < contEl; i++) sb.append(electronicos[i].descripcion()).append("\n");

        sb.append("\n=== ROPA ===\n");
        if (contRo == 0) sb.append("(Sin registros)\n"); else for (int i = 0; i < contRo; i++) sb.append(ropas[i].descripcion()).append("\n");

        sb.append("\n=== MEDICAMENTOS ===\n");
        if (contMe == 0) sb.append("(Sin registros)\n"); else for (int i = 0; i < contMe; i++) sb.append(medicamentos[i].descripcion()).append("\n");

        sb.append("\n=== BEBIDAS ===\n");
        if (contBe == 0) sb.append("(Sin registros)\n"); else for (int i = 0; i < contBe; i++) sb.append(bebidas[i].descripcion()).append("\n");

        return sb.toString();
    }

   
    public static boolean idExistsAlimento(String id) {
        for (int i = 0; i < contAl; i++) if (alimentos[i].getId().equalsIgnoreCase(id)) return true;
        return false;
    }
    public static boolean idExistsElectronico(String id) {
        for (int i = 0; i < contEl; i++) if (electronicos[i].getId().equalsIgnoreCase(id)) return true;
        return false;
    }
    public static boolean idExistsRopa(String id) {
        for (int i = 0; i < contRo; i++) if (ropas[i].getId().equalsIgnoreCase(id)) return true;
        return false;
    }
    public static boolean idExistsMedicamento(String id) {
        for (int i = 0; i < contMe; i++) if (medicamentos[i].getId().equalsIgnoreCase(id)) return true;
        return false;
    }
    public static boolean idExistsBebida(String id) {
        for (int i = 0; i < contBe; i++) if (bebidas[i].getId().equalsIgnoreCase(id)) return true;
        return false;
    }
}
