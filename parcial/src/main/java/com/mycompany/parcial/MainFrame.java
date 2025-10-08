package com.mycompany.parcial;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JTextArea areaTexto;

    public MainFrame() {
        setTitle("Sistema de Productos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLayout(new FlowLayout());

        JButton btnAlimento = new JButton("Agregar Alimento");
        JButton btnElectronico = new JButton("Agregar Electrónico");
        JButton btnRopa = new JButton("Agregar Ropa");
        JButton btnMedicamento = new JButton("Agregar Medicamento");
        JButton btnBebida = new JButton("Agregar Bebida");
        JButton btnMostrar = new JButton("Mostrar Todo");
        JButton btnSalir = new JButton("Salir");

        areaTexto = new JTextArea(15, 40);
        areaTexto.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTexto);

        add(btnAlimento);
        add(btnElectronico);
        add(btnRopa);
        add(btnMedicamento);
        add(btnBebida);
        add(btnMostrar);
        add(btnSalir);
        add(scroll);

        btnAlimento.addActionListener(e -> Main.agregarAlimento());
        btnElectronico.addActionListener(e -> Main.agregarElectronico());
        btnRopa.addActionListener(e -> Main.agregarRopa());
        btnMedicamento.addActionListener(e -> Main.agregarMedicamento());
        btnBebida.addActionListener(e -> Main.agregarBebida());
        btnMostrar.addActionListener(e -> areaTexto.setText(Main.mostrarTodoString()));
        btnSalir.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}
