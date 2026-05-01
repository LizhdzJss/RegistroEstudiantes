/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lizbe
 */
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

// La clase hereda de JFrame para la ventana e implementa ActionListener para los clics
public class RegistroEstudiantes extends JFrame implements ActionListener {

    // 1. DECLARACIÓN DE OBJETOS (COMPONENTES)
    // Campos para capturar texto simple (Práctica 2)
    private JTextField tfNombre, tfMatricula, tfPromedio;
    
    // Lista desplegable para la carrera (Práctica 4)
    private JComboBox<String> cbCarrera;
    
    // Botones de selección única para el turno (Práctica 6)
    private JRadioButton rbMatutino, rbVespertino, rbNocturno;
    private ButtonGroup bgTurno; // Para que solo se elija un turno a la vez
    
    // Casillas de selección múltiple para servicios (Práctica 6)
    private JCheckBox chkBiblioteca, chkDeportes, chkCafeteria;
    
    // Área de texto grande con barras de desplazamiento (Práctica 3)
    private JTextArea areaRegistros;
    private JScrollPane scroll;
    
    // Botón principal y Barra de Menú (Práctica 5)
    private JButton btnRegistrar;
    private JMenuBar menuBar;
    private JMenu menuArchivo;
    private JMenuItem miNuevo, miLimpiar, miExportar, miSalir;

    public RegistroEstudiantes() {
        // Configuración básica de la ventana
        setLayout(null); // Usamos diseño absoluto (coordenadas XY)
        setTitle("Sistema de Registro de Estudiantes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- SECCIÓN: BARRA DE MENÚ (Práctica 5) ---
        menuBar = new JMenuBar();
        setJMenuBar(menuBar); // Agrega la barra a la parte superior
        menuArchivo = new JMenu("Opciones");
        menuBar.add(menuArchivo);

        miNuevo = new JMenuItem("Nuevo registro");
        miLimpiar = new JMenuItem("Limpiar lista");
        miExportar = new JMenuItem("Exportar");
        miSalir = new JMenuItem("Salir");

        // Activamos la escucha de clics para cada item del menú
        miNuevo.addActionListener(this);
        miLimpiar.addActionListener(this);
        miExportar.addActionListener(this);
        miSalir.addActionListener(this);

        menuArchivo.add(miNuevo);
        menuArchivo.add(miLimpiar);
        menuArchivo.addSeparator(); // Línea divisoria
        menuArchivo.add(miExportar);
        menuArchivo.add(miSalir);

        // --- SECCIÓN: CAPTURA DE DATOS (JLabel y JTextField) ---
        JLabel l1 = new JLabel("Nombre:"); l1.setBounds(20, 20, 80, 25); add(l1);
        tfNombre = new JTextField(); tfNombre.setBounds(100, 20, 200, 25); add(tfNombre);

        JLabel l2 = new JLabel("Matrícula:"); l2.setBounds(20, 55, 80, 25); add(l2);
        tfMatricula = new JTextField(); tfMatricula.setBounds(100, 55, 200, 25); add(tfMatricula);

        JLabel l3 = new JLabel("Promedio:"); l3.setBounds(20, 90, 80, 25); add(l3);
        tfPromedio = new JTextField(); tfPromedio.setBounds(100, 90, 80, 25); add(tfPromedio);

        // --- SECCIÓN: SELECCIÓN (JComboBox y JRadioButton) ---
        JLabel l4 = new JLabel("Carrera:"); l4.setBounds(330, 20, 80, 25); add(l4);
        String[] carreras = {"Sistemas", "Industrial", "Civil", "Electrónica", "Mecánica"};
        cbCarrera = new JComboBox<>(carreras);
        cbCarrera.setBounds(400, 20, 150, 25);
        add(cbCarrera);

        JLabel l5 = new JLabel("Turno:"); l5.setBounds(330, 55, 80, 25); add(l5);
        rbMatutino = new JRadioButton("Matutino", true); rbMatutino.setBounds(400, 55, 100, 25);
        rbVespertino = new JRadioButton("Vespertino"); rbVespertino.setBounds(400, 80, 100, 25);
        rbNocturno = new JRadioButton("Nocturno"); rbNocturno.setBounds(400, 105, 100, 25);
        
        bgTurno = new ButtonGroup(); // Agrupamos los radios para exclusividad
        bgTurno.add(rbMatutino); bgTurno.add(rbVespertino); bgTurno.add(rbNocturno);
        add(rbMatutino); add(rbVespertino); add(rbNocturno);

        // --- SECCIÓN: OPCIONES MÚLTIPLES (JCheckBox) ---
        JLabel l6 = new JLabel("Servicios:"); l6.setBounds(20, 130, 80, 25); add(l6);
        chkBiblioteca = new JCheckBox("Biblioteca"); chkBiblioteca.setBounds(100, 130, 100, 25);
        chkDeportes = new JCheckBox("Deportes"); chkDeportes.setBounds(200, 130, 100, 25);
        chkCafeteria = new JCheckBox("Cafetería"); chkCafeteria.setBounds(300, 130, 100, 25);
        add(chkBiblioteca); add(chkDeportes); add(chkCafeteria);

        // --- SECCIÓN: ACCIÓN Y RESULTADO (JButton y JTextArea) ---
        btnRegistrar = new JButton("Registrar Estudiante");
        btnRegistrar.setBounds(100, 170, 450, 35);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);

        areaRegistros = new JTextArea();
        areaRegistros.setEditable(false); // No permite que el usuario escriba directo en la lista
        scroll = new JScrollPane(areaRegistros); // Agregamos barras de scroll (Práctica 3)
        scroll.setBounds(20, 220, 540, 150);
        add(scroll);
    }

    // 2. MANEJO DE EVENTOS (Qué pasa cuando haces clic)
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {
            registrar(); // Llama al método para procesar los datos
        } else if (e.getSource() == miNuevo) {
            limpiarCampos(); // Solo borra lo que el usuario está escribiendo
        } else if (e.getSource() == miLimpiar) {
            areaRegistros.setText(""); // Borra todo el historial del JTextArea
        } else if (e.getSource() == miExportar) {
            JOptionPane.showMessageDialog(this, "Simulando exportación de datos...");
        } else if (e.getSource() == miSalir) {
            System.exit(0); // Cierra la aplicación
        }
    }

    // 3. MÉTODOS DE LÓGICA
    private void registrar() {
        // Validación: revisamos si los campos de texto están vacíos
        if (tfNombre.getText().trim().isEmpty() || tfMatricula.getText().trim().isEmpty() || tfPromedio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Error: Llena todos los datos personales.");
            return; // Detiene el proceso si falta algo
        }

        // Obtener el turno seleccionado (JRadioButton)
        String turno = rbMatutino.isSelected() ? "Matutino" : (rbVespertino.isSelected() ? "Vespertino" : "Nocturno");

        // Obtener servicios (JCheckBox) - Concatenamos si están seleccionados
        String servicios = "";
        if (chkBiblioteca.isSelected()) servicios += " Biblio";
        if (chkDeportes.isSelected()) servicios += " Deporte";
        if (chkCafeteria.isSelected()) servicios += " Cafe";
        if (servicios.equals("")) servicios = "Ninguno";

        // Creamos la línea de texto con toda la información
        String datos = String.format("ESTUDIANTE: %s | ID: %s\n | %s\n | %s\n | Prom: %s\n | Serv: %s\n",
                tfNombre.getText(), tfMatricula.getText(), cbCarrera.getSelectedItem(), turno, tfPromedio.getText(), servicios);

        // Agregamos el registro al final del área de texto (Acumulación)
        areaRegistros.append(datos); 
        limpiarCampos(); // Preparamos la interfaz para el siguiente registro
    }

    private void limpiarCampos() {
        tfNombre.setText("");
        tfMatricula.setText("");
        tfPromedio.setText("");
        cbCarrera.setSelectedIndex(0);
        rbMatutino.setSelected(true);
        chkBiblioteca.setSelected(false);
        chkDeportes.setSelected(false);
        chkCafeteria.setSelected(false);
    }

    public static void main(String[] args) {
        RegistroEstudiantes ventana = new RegistroEstudiantes();
        ventana.setBounds(100, 100, 600, 450); // Tamaño de la ventana
        ventana.setResizable(false); // No permite cambiar tamaño (Práctica 2)
        ventana.setVisible(true); // Hace que la ventana aparezca
    }
}