package vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;

import modelo.ColumnaPredio;
import modelo.Predio;

/** Ventana principal. No contiene lógica de negocio, solo interfaz. */
public class VistaPredios extends JFrame {

    private final JComboBox<ColumnaPredio> cmbColumna = new JComboBox<>(ColumnaPredio.values());
    private final JTextField txtCriterio = new JTextField(25);
    private final JButton btnBuscar = new JButton("Buscar");
    private final JButton btnOrdenar = new JButton("Ordenar");
    private final JLabel lblTiempo = new JLabel("Tiempo: 00:00:00.000");
    private final JLabel lblEstado = new JLabel(" ");
    private final ModeloTablaPredios modeloTabla = new ModeloTablaPredios();
    private final JTable tabla = new JTable(modeloTabla);

    public VistaPredios() {
        super("Ordenamiento Predios");
        construirInterfaz();
    }

    private void construirInterfaz() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);

        JPanel barra = new JPanel();
        barra.setBorder(new EmptyBorder(6, 6, 6, 6));
        txtCriterio.setPreferredSize(new Dimension(260, 26));
        lblTiempo.setFont(lblTiempo.getFont().deriveFont(Font.BOLD));
        barra.add(cmbColumna);
        barra.add(txtCriterio);
        barra.add(btnBuscar);
        barra.add(btnOrdenar);
        barra.add(lblTiempo);

        tabla.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        tabla.getColumnModel().getColumn(0).setMaxWidth(80);
        tabla.setFillsViewportHeight(true);

        lblEstado.setBorder(new EmptyBorder(4, 8, 4, 8));

        add(barra, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);
    }

    // ---- Lo que el controlador puede leer ----

    public ColumnaPredio getColumnaSeleccionada() {
        return (ColumnaPredio) cmbColumna.getSelectedItem();
    }

    public String getCriterio() {
        return txtCriterio.getText().trim();
    }

    // ---- Eventos ----

    public void alBuscar(ActionListener accion) {
        btnBuscar.addActionListener(accion);
        txtCriterio.addActionListener(accion); // tecla Enter
    }

    public void alOrdenar(ActionListener accion) {
        btnOrdenar.addActionListener(accion);
    }

    // ---- Lo que el controlador puede mostrar ----

    public void mostrarPredios(Predio[] predios) {
        modeloTabla.setPredios(predios);
    }

    public void mostrarTiempo(String tiempo) {
        lblTiempo.setText("Tiempo: " + tiempo);
    }

    public void mostrarEstado(String mensaje) {
        lblEstado.setText(mensaje);
    }

    /** Selecciona las filas [inicio, fin] y desplaza la tabla hasta la primera. */
    public void seleccionarFilas(int inicio, int fin) {
        tabla.setRowSelectionInterval(inicio, fin);
        tabla.scrollRectToVisible(tabla.getCellRect(inicio, 0, true));
    }

    public void limpiarSeleccion() {
        tabla.clearSelection();
    }

    public void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}