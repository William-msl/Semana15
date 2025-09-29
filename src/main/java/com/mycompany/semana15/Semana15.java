
package com.mycompany.semana15;

/**
 *
 * @author Will Mzzl
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Semana15 {
    // Variables de la GUI
    DefaultListModel<String> listaModel; // Modelo para la lista
    JList<String> lista; // Lista de tareas
    JTextField textoTarea; // Campo donde se escribe la tarea

    public static void main(String[] args) {
        // Crear la ventana
        Semana15 app = new Semana15();
        app.crearVentana();
    }

    public void crearVentana() {
        JFrame ventana = new JFrame("Lista de Tareas - Semana15");
        ventana.setSize(400, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new BorderLayout());

        // Panel para agregar tarea
        JPanel panelArriba = new JPanel();
        panelArriba.setLayout(new BorderLayout());

        textoTarea = new JTextField();
        JButton botonAgregar = new JButton("Añadir Tarea");

        panelArriba.add(textoTarea, BorderLayout.CENTER);
        panelArriba.add(botonAgregar, BorderLayout.EAST);

        ventana.add(panelArriba, BorderLayout.NORTH);

        // Lista de tareas
        listaModel = new DefaultListModel<>();
        lista = new JList<>(listaModel);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ventana.add(new JScrollPane(lista), BorderLayout.CENTER);

        // Panel con botones para completar y eliminar
        JPanel panelAbajo = new JPanel();
        JButton botonCompletar = new JButton("Marcar como Completada");
        JButton botonEliminar = new JButton("Eliminar Tarea");
        panelAbajo.add(botonCompletar);
        panelAbajo.add(botonEliminar);

        ventana.add(panelAbajo, BorderLayout.SOUTH);

        // Eventos
        // Agregar tarea al presionar el botón o Enter
        botonAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarTarea();
            }
        });

        textoTarea.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarTarea();
            }
        });

        // Marcar tarea como completada
        botonCompletar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int indice = lista.getSelectedIndex();
                if (indice != -1) {
                    String t = listaModel.get(indice);
                    if (!t.startsWith("[X] ")) {
                        listaModel.set(indice, "[X] " + t);
                    }
                }
            }
        });

        // Eliminar tarea
        botonEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int indice = lista.getSelectedIndex();
                if (indice != -1) {
                    listaModel.remove(indice);
                }
            }
        });

        ventana.setVisible(true);
    }

    // Función para agregar tarea
    public void agregarTarea() {
        String tarea = textoTarea.getText();
        if (!tarea.equals("")) {
            listaModel.addElement(tarea);
            textoTarea.setText(""); // Limpiar el campo
        }
    }
}

