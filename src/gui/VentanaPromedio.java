package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import clases.ModeloDatos;
import clases.Procesos;
import entidades.Estudiante;

public class VentanaPromedio extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JTextField txtMateria;
    private JTextField txtNombre;
    private JTextField txtNota1;
    private JTextField txtNota2;
    private JTextField txtNota3;
    private JTextField txtDocumento;

    private JButton btnCalcular;
    private JButton btnLimpiar;
    private JButton btnConsultaIndividual;
    private JButton btnLista;
    private JButton btnEliminar;

    private JLabel lblResultado;

    private JScrollPane scrollPane;
    private JTextArea textArea;

    private Procesos misProcesos;
    private ModeloDatos miModelo;

    public VentanaPromedio() {

        misProcesos = new Procesos();
        miModelo = new ModeloDatos();
        new VentanaLista(miModelo).setVisible(true);

        setTitle("Promedio estudiantes");
        setSize(659, 572);
        setLayout(null);
        setLocationRelativeTo(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {
    	
    	JLabel lblDocumento = new JLabel("Documento:");
    	lblDocumento.setBounds(24, 90, 72, 22);

    	txtDocumento = new JTextField();
    	txtDocumento.setBounds(106, 93, 201, 19);

    	add(lblDocumento);
    	add(txtDocumento);

        JLabel lblTitulo = new JLabel("SISTEMA CONTROL DE NOTAS");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 25));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(10, 26, 606, 59);
        
        

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(24, 117, 72, 22);

        txtNombre = new JTextField();
        txtNombre.setBounds(106, 120, 201, 19);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(348, 117, 72, 22);

        txtMateria = new JTextField();
        txtMateria.setBounds(430, 120, 180, 19);

        JLabel lblNota1 = new JLabel("Nota1:");
        lblNota1.setBounds(24, 159, 72, 22);

        txtNota1 = new JTextField();
        txtNota1.setBounds(106, 162, 96, 19);

        JLabel lblNota2 = new JLabel("Nota2:");
        lblNota2.setBounds(227, 162, 72, 22);

        txtNota2 = new JTextField();
        txtNota2.setBounds(309, 165, 96, 19);

        JLabel lblNota3 = new JLabel("Nota3:");
        lblNota3.setBounds(431, 162, 72, 22);

        txtNota3 = new JTextField();
        txtNota3.setBounds(513, 165, 96, 19);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(24, 215, 586, 22);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(24, 276, 150, 21);
        btnCalcular.addActionListener(this);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(180, 276, 150, 21);
        btnLimpiar.addActionListener(this);

        btnConsultaIndividual = new JButton("Consultar");
        btnConsultaIndividual.setBounds(340, 276, 150, 21);
        btnConsultaIndividual.addActionListener(this);

        btnLista = new JButton("Lista");
        btnLista.setBounds(500, 276, 150, 21);
        btnLista.addActionListener(this);
        
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(300, 300, 150, 21);
        btnEliminar.addActionListener(this);

        scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 319, 586, 206);

        textArea = new JTextArea();
        scrollPane.setViewportView(textArea);

        add(lblTitulo);
        add(lblNombre);
        add(txtNombre);
        add(lblMateria);
        add(txtMateria);
        add(lblNota1);
        add(txtNota1);
        add(lblNota2);
        add(txtNota2);
        add(lblNota3);
        add(txtNota3);
        add(lblResultado);
        add(btnCalcular);
        add(btnLimpiar);
        add(btnConsultaIndividual);
        add(btnLista);
        add(scrollPane);
        add(btnEliminar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {
            calcular();
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        } else if (e.getSource() == btnConsultaIndividual) {
            consultaIndividual();
            
        } else if (e.getSource() == btnLista) {
                new VentanaLista(miModelo).setVisible(true);
            
        } else if (e.getSource() == btnEliminar) {
            String doc = JOptionPane.showInputDialog("Documento del estudiante:");
            if (miModelo.eliminarEstudiante(doc)) {
                JOptionPane.showMessageDialog(null, "Estudiante eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "No existe el estudiante");
            }
        }
    }

    private void calcular() {

        Estudiante miEstudiante = new Estudiante();

        miEstudiante.setNombre(txtNombre.getText());
        miEstudiante.setMateria(txtMateria.getText());

        miEstudiante.setNota1(Double.parseDouble(txtNota1.getText()));
        miEstudiante.setNota2(Double.parseDouble(txtNota2.getText()));
        miEstudiante.setNota3(Double.parseDouble(txtNota3.getText()));
        miEstudiante.setDocumento(txtDocumento.getText());

        double promedio = misProcesos.calcularPromedio(miEstudiante);

        if (promedio != -1) {

            miEstudiante.setPromedio(promedio);

            lblResultado.setText(
                "Resultado: Hola " + miEstudiante.getNombre() +
                ", su promedio es: " + promedio
            );
            
            if (promedio < 3.5) {
                lblResultado.setText(
                    "Resultado: Hola " + miEstudiante.getNombre() +
                    ", su promedio es: " + promedio + " (REPROBADO)"
                );
                lblResultado.setForeground(Color.red);
            } else {
                lblResultado.setText(
                    "Resultado: Hola " + miEstudiante.getNombre() +
                    ", su promedio es: " + promedio + " (APROBADO)"
                );
                lblResultado.setForeground(Color.blue);
            }

            String registro = miModelo.registrarEstudiante(miEstudiante);
            if (!registro.equals("ok")) {
                JOptionPane.showMessageDialog(
                    null, registro, "ADVERTENCIA",
                    JOptionPane.WARNING_MESSAGE
                );
            }

        } else {
            lblResultado.setText(
                "Revise los datos, porque no pueden ser negativos ni mayores a 5"
            );
            lblResultado.setForeground(Color.red);
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtMateria.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblResultado.setText("Resultado:");
        lblResultado.setForeground(Color.black);
    }

    private void consultarLista() {
        String lista = miModelo.imprimirListaEstudiantes();
        textArea.setText(lista);
    }

    private void consultaIndividual() {

        String nombre = JOptionPane.showInputDialog(
            "Ingrese el nombre del estudiante a consultar"
        );

        Estudiante estudianteEncontrado =
            miModelo.consultaEstudiante(nombre);

        if (estudianteEncontrado != null) {

            txtNombre.setText(estudianteEncontrado.getNombre());
            txtMateria.setText(estudianteEncontrado.getMateria());
            txtNota1.setText(estudianteEncontrado.getNota1() + "");
            txtNota2.setText(estudianteEncontrado.getNota2() + "");
            txtNota3.setText(estudianteEncontrado.getNota3() + "");

            lblResultado.setText(
                "El promedio es: " + estudianteEncontrado.getPromedio()
            );

        } else {
            JOptionPane.showMessageDialog(
                null,
                "No se encuentra el estudiante",
                "ADVERTENCIA",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }
}
