package gui;

import javax.swing.*;
import clases.ModeloDatos;

public class VentanaLista extends JFrame {

    private JTextArea areaTexto;
    private ModeloDatos modelo;

    public VentanaLista(ModeloDatos modelo) {

        this.modelo = modelo;

        setTitle("Lista de Estudiantes");
        setSize(500, 400);
        setLocationRelativeTo(null);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
   

        JScrollPane scroll = new JScrollPane(areaTexto);
        add(scroll);

        cargarLista();
    }

    private void cargarLista() {
        areaTexto.setText(modelo.imprimirListaEstudiantes());
    }
}