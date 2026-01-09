package trabajo_de_enfoque;

import java.awt.*;
import java.awt.event.ActionEvent; // Ahora se usa en los botones
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.util.Date; // Ahora se usa para la fecha
import java.text.SimpleDateFormat;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtExpediente, txtCliente, txtDni, txtDireccionFacturacion, txtMeses;
	private JTextField txtIdVivienda, txtDireccionVivienda, txtPrecio;
	private JSpinner spinnerFecha;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				VentanaPrincipal frame = new VentanaPrincipal();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public VentanaPrincipal() {
		setTitle("SmartOcupation - Registro de Alquileres");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 600);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 10));
		
		JLabel lblTitulo = new JLabel("GESTIÓN INTEGRAL DE ALQUILER");
		lblTitulo.setForeground(new Color(0, 51, 102));
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblTitulo, BorderLayout.NORTH);
		
		JPanel panelCentral = new JPanel();
		panelCentral.setLayout(null);
		contentPane.add(panelCentral, BorderLayout.CENTER);

		int xLabel = 30, xField = 220, anchoField = 350;

		// --- SECCIÓN 1: DATOS DEL ALQUILER ---
		panelCentral.add(crearSeccion("DATOS DEL ALQUILER", 10));
		panelCentral.add(crearLabel("Nº Expediente:", xLabel, 40));
		txtExpediente = crearField(xField, 37, 150, panelCentral);

		panelCentral.add(crearLabel("Fecha de Entrada:", xLabel, 75));
		spinnerFecha = new JSpinner(new SpinnerDateModel());
		spinnerFecha.setEditor(new JSpinner.DateEditor(spinnerFecha, "dd/MM/yyyy"));
		spinnerFecha.setBounds(xField, 72, 120, 25);
		panelCentral.add(spinnerFecha);

		panelCentral.add(crearLabel("Tiempo estimado (meses):", xLabel, 110));
		txtMeses = crearField(xField, 107, 50, panelCentral);

		// --- SECCIÓN 2: DATOS DEL CLIENTE ---
		panelCentral.add(crearSeccion("DATOS DEL CLIENTE Y FACTURACIÓN", 155));
		panelCentral.add(crearLabel("Nombre Completo:", xLabel, 185));
		txtCliente = crearField(xField, 182, anchoField, panelCentral);

		panelCentral.add(crearLabel("DNI / CIF:", xLabel, 220));
		txtDni = crearField(xField, 217, 150, panelCentral);

		panelCentral.add(crearLabel("Dirección Facturación:", xLabel, 255));
		txtDireccionFacturacion = crearField(xField, 252, anchoField, panelCentral);

		// --- SECCIÓN 3: DATOS DE LA VIVIENDA ---
		panelCentral.add(crearSeccion("DATOS DE LA VIVIENDA", 305));
		panelCentral.add(crearLabel("ID Vivienda:", xLabel, 335));
		txtIdVivienda = crearField(xField, 332, 150, panelCentral);

		panelCentral.add(crearLabel("Dirección Vivienda:", xLabel, 370));
		txtDireccionVivienda = crearField(xField, 367, anchoField, panelCentral);

		panelCentral.add(crearLabel("Precio Mensual (€):", xLabel, 405));
		txtPrecio = crearField(xField, 402, 100, panelCentral);

		// --- PANEL DE BOTONES ---
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		contentPane.add(panelBotones, BorderLayout.SOUTH);
		
		JButton btnBuscar = new JButton("Buscar Disponibilidad");
		panelBotones.add(btnBuscar);
		
		JButton btnInforme = new JButton("Generar Contrato/Informe");
		panelBotones.add(btnInforme);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.setBackground(new Color(255, 204, 204));
		panelBotones.add(btnSalir);

		// LÓGICA: BUSCAR DISPONIBILIDAD (Usa dirección y meses)
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String meses = txtMeses.getText();
				String direccion = txtDireccionVivienda.getText();
				
				if(direccion.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Escriba la dirección para buscar disponibilidad.");
				} else {
					JOptionPane.showMessageDialog(null, "Buscando viviendas en " + direccion + " por un periodo de " + meses + " meses.");
				}
			}
		});

		// LÓGICA: GENERAR INFORME (Usa TODOS los campos para que no haya avisos)
		btnInforme.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Date fechaSeleccionada = (Date) spinnerFecha.getValue();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				
				String resumen = "CONTRATO GENERADO:\n" +
								 "----------------------------\n" +
								 "Expediente: " + txtExpediente.getText() + "\n" +
								 "Cliente: " + txtCliente.getText() + " (DNI: " + txtDni.getText() + ")\n" +
								 "Facturar en: " + txtDireccionFacturacion.getText() + "\n" +
								 "Vivienda en: " + txtDireccionVivienda.getText() + " (ID: " + txtIdVivienda.getText() + ")\n" +
								 "Fecha inicio: " + sdf.format(fechaSeleccionada) + "\n" +
								 "Precio: " + txtPrecio.getText() + "€/mes";
				
				JOptionPane.showMessageDialog(null, resumen, "Informe Completo", JOptionPane.INFORMATION_MESSAGE);
			}
		});

		btnSalir.addActionListener(e -> System.exit(0));
	}

	private JLabel crearSeccion(String titulo, int y) {
		JLabel l = new JLabel(titulo);
		l.setFont(new Font("Tahoma", Font.BOLD, 12));
		l.setBounds(30, y, 300, 14);
		return l;
	}

	private JLabel crearLabel(String texto, int x, int y) {
		JLabel l = new JLabel(texto);
		l.setBounds(x, y, 180, 14);
		return l;
	}

	private JTextField crearField(int x, int y, int ancho, JPanel panel) {
		JTextField f = new JTextField();
		f.setBounds(x, y, ancho, 20);
		panel.add(f);
		return f;
	}
}