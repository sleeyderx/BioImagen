package bioimagen.interfaces;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;
import java.util.HashMap;
import java.util.Map;
import java.sql.Connection;
import bioimagen.controlador.TicketDAO;
import java.util.List;
import bioimagen.controlador.EstudioDAO;
import bioimagen.modelo.Estudio;
import bioimagen.modelo.Sesion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class FormVentas extends javax.swing.JInternalFrame {

	bioimagen.modelo.Ticket ticket = new bioimagen.modelo.Ticket();
	private String ramaSeleccionada;
	private int contadorFiltrados;
	private String codFijo;
	private int dia;
	private double totalVenta;
	private String diaFormateado;
	private String nombreEstudio;
	private String codigoFijo;
	private String metodoPago;
	private String nombreClasePrincipal;
	private double total;
	private String idEstudio;
	private String precioEstudio;
	private String ramaEstudio;
	private String idUsuario;
	private String nombreUsuario;

	public FormVentas() {
		initComponents();
		iniciarComponentesVenta();
	}

	public void iniciarComponentesVenta() {
		cmbRamas.removeAllItems();
		cmbRamas.addItem("- Seleccionar Rama -");
		cmbRamas.addItem("Rayos X");
		cmbRamas.addItem("Estudios Especiales (RX)");
		cmbRamas.addItem("Ultrasonido");
		cmbRamas.addItem("Estudios Especiales (US)");
		cmbRamas.addItem("Hematología");
		cmbRamas.addItem("Uroanálisis");
		cmbRamas.addItem("Coagulación");
		cmbRamas.addItem("Serología");
		cmbRamas.addItem("Química Clínica");
		cmbRamas.addItem("Inmunología");
		cmbRamas.addItem("Subrrogados");

		cmbEstudios.removeAllItems();
		cmbEstudios.addItem("- Selecciona una Rama primero -");

		cmbAtiende.removeAllItems();
		cmbAtiende.addItem("- Seleccionar Quién Atiende -");

		TicketDAO ticketDao = new TicketDAO();
		List<String[]> personal = ticketDao.listarPersonalMedico();

		for (String[] medico : personal) {
			cmbAtiende.addItem(medico[0] + " - " + medico[1]);
		}

		jdFechaHoy.setDate(new java.util.Date());

		DefaultTableModel modeloCarrito = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		modeloCarrito.addColumn("ID Estudio");
		modeloCarrito.addColumn("Estudio");
		modeloCarrito.addColumn("Rama");
		modeloCarrito.addColumn("Precio ($)");
		modeloCarrito.addColumn("ID Atiende");
		modeloCarrito.addColumn("Personal que Atiende");
		modeloCarrito.addColumn("Codigo Fijo");

		tblCarrito.setModel(modeloCarrito);

		tblCarrito.getColumnModel().getColumn(6).setMinWidth(0);
		tblCarrito.getColumnModel().getColumn(6).setMaxWidth(0);
		tblCarrito.getColumnModel().getColumn(6).setPreferredWidth(0);
	}

	@SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jPanel1 = new javax.swing.JPanel();
                txtNombrePaciente = new javax.swing.JTextField();
                jdFechaHoy = new com.toedter.calendar.JDateChooser();
                jdFechaNacimiento = new com.toedter.calendar.JDateChooser();
                txtPeso = new javax.swing.JTextField();
                txtDoctorRemitente = new javax.swing.JTextField();
                jPanel2 = new javax.swing.JPanel();
                cmbRamas = new javax.swing.JComboBox<>();
                cmbEstudios = new javax.swing.JComboBox<>();
                cmbAtiende = new javax.swing.JComboBox<>();
                btnAgregarEstudio = new javax.swing.JButton();
                jLabel7 = new javax.swing.JLabel();
                jSeparator1 = new javax.swing.JSeparator();
                jPanel3 = new javax.swing.JPanel();
                jScrollPane1 = new javax.swing.JScrollPane();
                tblCarrito = new javax.swing.JTable();
                jPanel4 = new javax.swing.JPanel();
                lblTotal = new javax.swing.JLabel();
                btnFinalizarVenta = new javax.swing.JButton();
                cmbMetodoPago = new javax.swing.JComboBox<>();
                txtCurp = new javax.swing.JTextField();
                jLabel1 = new javax.swing.JLabel();
                jLabel2 = new javax.swing.JLabel();
                jLabel3 = new javax.swing.JLabel();
                jLabel4 = new javax.swing.JLabel();
                jLabel5 = new javax.swing.JLabel();
                jLabel6 = new javax.swing.JLabel();
                btnBuscarDoctor = new javax.swing.JButton();
                txtTelefono = new javax.swing.JTextField();
                jLabel8 = new javax.swing.JLabel();

                setClosable(true);
                setIconifiable(true);
                setMaximizable(true);
                setResizable(true);
                getContentPane().setLayout(new java.awt.GridLayout(1, 2));

                jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Informacion del paciente"));
                jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

                txtNombrePaciente.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                jPanel1.add(txtNombrePaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 280, -1));
                jPanel1.add(jdFechaHoy, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 280, -1));
                jPanel1.add(jdFechaNacimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 280, -1));
                jPanel1.add(txtPeso, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, 280, -1));

                txtDoctorRemitente.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                jPanel1.add(txtDoctorRemitente, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, 280, -1));

                cmbRamas.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                cmbRamas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
                cmbRamas.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                cmbRamasActionPerformed(evt);
                        }
                });

                cmbEstudios.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                cmbEstudios.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

                cmbAtiende.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                cmbAtiende.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

                btnAgregarEstudio.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                btnAgregarEstudio.setText("Agregar Estudio");
                btnAgregarEstudio.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnAgregarEstudioActionPerformed(evt);
                        }
                });

                jLabel7.setText("Estudios a realizar:");

                javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
                jPanel2.setLayout(jPanel2Layout);
                jPanel2Layout.setHorizontalGroup(
                        jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(btnAgregarEstudio)
                                                .addComponent(cmbRamas, 0, 280, Short.MAX_VALUE)
                                                .addComponent(cmbEstudios, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(cmbAtiende, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(jLabel7))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 517, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                );
                jPanel2Layout.setVerticalGroup(
                        jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(3, 3, 3)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbRamas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(44, 44, 44)
                                .addComponent(cmbEstudios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(45, 45, 45)
                                .addComponent(cmbAtiende, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32)
                                .addComponent(btnAgregarEstudio)
                                .addGap(50, 50, 50))
                );

                jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 530, 310));

                jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Estudios seleccionados"));
                jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

                tblCarrito.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                tblCarrito.setModel(new javax.swing.table.DefaultTableModel(
                        new Object [][] {
                                {null, null, null, null, null, null},
                                {null, null, null, null, null, null},
                                {null, null, null, null, null, null},
                                {null, null, null, null, null, null}
                        },
                        new String [] {
                                "ID Estudio", "Estudio", "Rama", "Precio ($)", "ID Atiende", "Personal que Atiende"
                        }
                ));
                jScrollPane1.setViewportView(tblCarrito);

                jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 18, 740, 510));

                btnFinalizarVenta.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                btnFinalizarVenta.setText("Finalizar solicitud");
                btnFinalizarVenta.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnFinalizarVentaActionPerformed(evt);
                        }
                });

                cmbMetodoPago.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                cmbMetodoPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Efectivo", "Transferencia" }));

                javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
                jPanel4.setLayout(jPanel4Layout);
                jPanel4Layout.setHorizontalGroup(
                        jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(lblTotal)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 204, Short.MAX_VALUE)
                                .addComponent(cmbMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(80, 80, 80)
                                .addComponent(btnFinalizarVenta)
                                .addGap(50, 50, 50))
                );
                jPanel4Layout.setVerticalGroup(
                        jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(26, 26, 26)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(lblTotal)
                                        .addComponent(btnFinalizarVenta)
                                        .addComponent(cmbMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(55, Short.MAX_VALUE))
                );

                jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 531, -1, -1));

                jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, 750, 660));

                txtCurp.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                jPanel1.add(txtCurp, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 280, -1));

                jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel1.setText("Nombre del Paciente:");
                jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, -1, -1));

                jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel2.setText("Fecha del Estudio :");
                jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

                jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel3.setText("Fecha de Nacimiento del Paciente:");
                jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, -1, -1));

                jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel4.setText("CURP:");
                jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, -1, -1));

                jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel5.setText("Peso: ");
                jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, -1, -1));

                jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel6.setText("Nombre del Doctor:");
                jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 290, -1, -1));

                btnBuscarDoctor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                btnBuscarDoctor.setText("Buscar Doctor");
                btnBuscarDoctor.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnBuscarDoctorActionPerformed(evt);
                        }
                });
                jPanel1.add(btnBuscarDoctor, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 310, 120, -1));

                txtTelefono.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                jPanel1.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 100, 180, -1));

                jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel8.setText("Numero de Telefono:");
                jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 80, -1, -1));

                getContentPane().add(jPanel1);

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void cmbRamasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRamasActionPerformed
		if (cmbRamas.getSelectedItem() == null) {
			return;
		}

		ramaSeleccionada = cmbRamas.getSelectedItem().toString();

		if (ramaSeleccionada.equals("- Seleccionar Rama -")) {
			cmbEstudios.removeAllItems();
			cmbEstudios.addItem("- Selecciona una Rama primero -");
			return;
		}

		// Limpiamos los estudios viejos para cargar los nuevos
		cmbEstudios.removeAllItems();

		EstudioDAO estudioDao = new EstudioDAO();
		List<Estudio> todosLosEstudios = estudioDao.listarEstudios();

		contadorFiltrados = 0;
		for (Estudio est : todosLosEstudios) {
			if (est.getRamaEstudio().equalsIgnoreCase(ramaSeleccionada)) {

				codFijo = est.getCodigoFijo();
				if (codFijo == null || codFijo.trim().isEmpty()) {
					codFijo = "NORMAL";
				}

				cmbEstudios.addItem(est.getIdEstudio() + " - " + est.getNombreEstudio() + " - $" + est.getCostoEstudio() + " - " + codFijo);
				contadorFiltrados++;
			}
		}

		if (contadorFiltrados == 0) {
			cmbEstudios.addItem("- No hay estudios en esta rama -");
		}
        }//GEN-LAST:event_cmbRamasActionPerformed

        private void btnAgregarEstudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEstudioActionPerformed
		if (cmbRamas.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(this, "Por favor, selecciona una Rama Médica.", "Validación", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (cmbEstudios.getSelectedItem() == null || cmbEstudios.getSelectedItem().toString().startsWith("-")) {
			JOptionPane.showMessageDialog(this, "Por favor, selecciona un Estudio de la lista.", "Validación", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (cmbAtiende.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(this, "Por favor, selecciona a la Asistente o Técnica que atenderá el estudio.", "Validación", JOptionPane.WARNING_MESSAGE);
			return;
		}

		String[] datosEstudio = cmbEstudios.getSelectedItem().toString().split(" - ");
		idEstudio = datosEstudio[0];
		nombreEstudio = datosEstudio[1];
		precioEstudio = datosEstudio[2].replace("$", ""); // Le quitamos el signo de pesos

		codigoFijo = "";
		if (datosEstudio.length >= 4) {
			codigoFijo = datosEstudio[3].trim();
			if (codigoFijo.equalsIgnoreCase("NORMAL")) {
				codigoFijo = ""; //con la etiqueta "NORMAL" limpiamos para el nuevo codigo 
			}
		}

		ramaEstudio = cmbRamas.getSelectedItem().toString();

		String[] datosAtiende = cmbAtiende.getSelectedItem().toString().split(" - ");
		idUsuario = datosAtiende[0]; // id_usu de la BD
		nombreUsuario = datosAtiende[1];

		// Validar que el estudio no esté ya repetido en el carrito actual
		DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();

		Object[] nuevaFila = new Object[7];

		nuevaFila[0] = idEstudio;       // Columna 0: ID Estudio
		nuevaFila[1] = nombreEstudio;   // Columna 1: Estudio
		nuevaFila[2] = ramaEstudio;     // Columna 2: Rama
		nuevaFila[3] = precioEstudio;   // Columna 3: Precio ($)
		nuevaFila[4] = idUsuario;       // Columna 4: ID Atiende
		nuevaFila[5] = nombreUsuario;   // Columna 5: Personal que Atiende 
		nuevaFila[6] = codigoFijo;      // Columna 6: Código Fijo

		modelo.addRow(nuevaFila);

		// Actualizar el gran total acumulado abajo
		actualizarTotalCarrito();

        }//GEN-LAST:event_btnAgregarEstudioActionPerformed

	public String generarCodigoEstudio(String nombreEstudio) {
		StringBuilder iniciales = new StringBuilder();
		String[] palabras = nombreEstudio.split(" ");

		for (String palabra : palabras) {
			if (!palabra.trim().isEmpty()) {
				iniciales.append(palabra.trim().toUpperCase().charAt(0));
			}
		}

		java.util.Calendar cal = java.util.Calendar.getInstance();
		dia = cal.get(java.util.Calendar.DAY_OF_MONTH);
		diaFormateado = String.format("%02d", dia);

		return iniciales.toString() + diaFormateado;
	}

        private void btnFinalizarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarVentaActionPerformed

		DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();

		if (txtNombrePaciente.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Por favor, ingresa el nombre del paciente.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (jdFechaHoy.getDate() == null || jdFechaNacimiento.getDate() == null) {
			JOptionPane.showMessageDialog(this, "Por favor, selecciona fechas válidas.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (txtPeso.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Por favor, ingresa el peso del paciente.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (txtDoctorRemitente.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Por favor, ingresa el doctor que remite al paciente.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (modelo.getRowCount() == 0) {
			JOptionPane.showMessageDialog(this, "El carrito está vacío. Agrega al menos un estudio para poder vender.", "Carrito Vacío", JOptionPane.WARNING_MESSAGE);
			return;
		}

		String curpTexto = txtCurp.getText().trim().toUpperCase();
		if (!curpTexto.isEmpty() && curpTexto.length() != 18) {
			JOptionPane.showMessageDialog(this, "Si ingresas una CURP, debe tener exactamente 18 caracteres.", "Formato Incorrecto", JOptionPane.WARNING_MESSAGE);
			return;
		}
		ticket.setCurp(curpTexto);

		try {
			ticket.setFolio("");
			ticket.setNombrePaciente(txtNombrePaciente.getText().trim());
			ticket.setFechaHoy(jdFechaHoy.getDate());
			ticket.setFechaNacimiento(jdFechaNacimiento.getDate());
			ticket.setPesoPaciente(Integer.parseInt(txtPeso.getText().trim()));
			ticket.setDoctorRemitente(txtDoctorRemitente.getText().trim());
			ticket.setTelefono(txtTelefono.getText().trim());

			metodoPago = cmbMetodoPago.getSelectedItem().toString();
			ticket.setMetodoPago(metodoPago);

			ticket.setIdUsuarioRegistro(Sesion.getIdUsuario());

			totalVenta = 0.0;
			for (int i = 0; i < modelo.getRowCount(); i++) {
				totalVenta += Double.parseDouble(modelo.getValueAt(i, 3).toString());
			}
			ticket.setTotalPagar(totalVenta);

			java.util.List<bioimagen.modelo.TicketDetalle> listaDetalles = new java.util.ArrayList<>();

			for (int i = 0; i < modelo.getRowCount(); i++) {
				bioimagen.modelo.TicketDetalle detalle = new bioimagen.modelo.TicketDetalle();

				detalle.setIdEstudio(Integer.parseInt(modelo.getValueAt(i, 0).toString()));
				detalle.setIdUsuario(Integer.parseInt(modelo.getValueAt(i, 4).toString())); // El doctor asignado al estudio
				detalle.setPrecioCongelado(Double.parseDouble(modelo.getValueAt(i, 3).toString()));

				nombreEstudio = modelo.getValueAt(i, 1).toString();

				Object valorCodigoFijo = modelo.getValueAt(i, 6);
				codigoFijo = (valorCodigoFijo != null) ? valorCodigoFijo.toString().trim() : "";

				String codigoFinal = "";
				if (!codigoFijo.isEmpty()) {
					codigoFinal = codigoFijo;
				} else {
					codigoFinal = generarCodigoEstudio(nombreEstudio);
				}

				detalle.setCodigoEstudio(codigoFinal);
				listaDetalles.add(detalle);
			}
			ticket.setDetalles(listaDetalles);

			bioimagen.controlador.TicketDAO ticketDao = new bioimagen.controlador.TicketDAO();

			if (ticketDao.guardarVenta(ticket)) {

				int idTicketActual = ticketDao.obtenerUltimoIdTicket();

				try {
					java.sql.Connection con = bioimagen.conexion.Conexion.getConexion();
					java.io.InputStream rutaReporte = getClass().getResourceAsStream("/reportes/BioImagen.jrxml");

					if (rutaReporte == null) {
						javax.swing.JOptionPane.showMessageDialog(this, "No se encontró el archivo del reporte dentro del sistema.", "Error de Reporte", javax.swing.JOptionPane.ERROR_MESSAGE);
						return;
					}

					net.sf.jasperreports.engine.JasperReport jasperReport = net.sf.jasperreports.engine.JasperCompileManager.compileReport(rutaReporte);
					java.util.Map<String, Object> parametros = new java.util.HashMap<>();

					// Le mandamos el ID real de esta venta a Jasper
					parametros.put("PARAM_ID_TICKET", idTicketActual);

					net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(jasperReport, parametros, con);

					//Creamos la Ventana (JDialog) personalizada
					javax.swing.JDialog ventanaVistaPrevia = new javax.swing.JDialog((java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this), "Vista Previa del Recibo - Folio/ID: " + idTicketActual, true);
					ventanaVistaPrevia.setSize(900, 700);
					ventanaVistaPrevia.setLocationRelativeTo(this);
					ventanaVistaPrevia.setLayout(new java.awt.BorderLayout());

					net.sf.jasperreports.swing.JRViewer visorJasper = new net.sf.jasperreports.swing.JRViewer(jasperPrint);

					visorJasper.getComponent(0).setVisible(false);

					javax.swing.JPanel panelAbajo = new javax.swing.JPanel();
					panelAbajo.setBackground(new java.awt.Color(50, 50, 50));

					javax.swing.JButton btnImprimir = new javax.swing.JButton(" IMPRIMIR RECIBO");
					btnImprimir.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
					btnImprimir.setBackground(new java.awt.Color(0, 153, 51));
					btnImprimir.setForeground(java.awt.Color.BLACK);

					//  forzar el tamaño de la hoja
					btnImprimir.addActionListener(new java.awt.event.ActionListener() {
						public void actionPerformed(java.awt.event.ActionEvent e) {
							try {
								net.sf.jasperreports.engine.export.JRPrintServiceExporter exporter = new net.sf.jasperreports.engine.export.JRPrintServiceExporter();
								exporter.setExporterInput(new net.sf.jasperreports.export.SimpleExporterInput(jasperPrint));

								net.sf.jasperreports.export.SimplePrintServiceExporterConfiguration config = new net.sf.jasperreports.export.SimplePrintServiceExporterConfiguration();

								// Forzamos Tamaño Carta 🔥
								javax.print.attribute.PrintRequestAttributeSet printAttributes = new javax.print.attribute.HashPrintRequestAttributeSet();
								printAttributes.add(javax.print.attribute.standard.MediaSizeName.NA_LETTER);

								config.setPrintRequestAttributeSet(printAttributes);
								config.setDisplayPrintDialog(true);
								config.setDisplayPageDialog(false);

								exporter.setConfiguration(config);
								exporter.exportReport();

							} catch (Exception ex) {
								javax.swing.JOptionPane.showMessageDialog(ventanaVistaPrevia, "Error al imprimir: " + ex.getMessage(), "Error de Impresión", javax.swing.JOptionPane.ERROR_MESSAGE);
							}
						}
					});

					panelAbajo.add(btnImprimir);
					ventanaVistaPrevia.add(visorJasper, java.awt.BorderLayout.CENTER);
					ventanaVistaPrevia.add(panelAbajo, java.awt.BorderLayout.SOUTH);

					ventanaVistaPrevia.setVisible(true);

				} catch (Exception e) {
					javax.swing.JOptionPane.showMessageDialog(this, "Error al generar el PDF: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
				}

				limpiarFormularioVenta();
			

		}else {
				javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar la venta en la base de datos.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
			}

	}
	catch (NumberFormatException e

	
		) {
			JOptionPane.showMessageDialog(this, "Por favor, verifica que el peso sea un número entero válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
	}

        }//GEN-LAST:event_btnFinalizarVentaActionPerformed

        private void btnBuscarDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarDoctorActionPerformed

		nombreClasePrincipal = this.getClass().getSimpleName();

		JDialog ventanaBuscar = new JDialog((java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this), "Buscador de Médicos Remitentes", true);

		ventanaBuscar.setSize(450, 400);
		ventanaBuscar.setLayout(new java.awt.BorderLayout(10, 10));
		ventanaBuscar.setLocationRelativeTo(this);

		javax.swing.JPanel panelSuperior = new javax.swing.JPanel(new java.awt.BorderLayout(5, 5));
		panelSuperior.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 5, 10));

		javax.swing.JLabel lblBuscar = new javax.swing.JLabel("Escribe el nombre o apellido:");
		javax.swing.JTextField txtFiltro = new javax.swing.JTextField();

		panelSuperior.add(lblBuscar, java.awt.BorderLayout.WEST);
		panelSuperior.add(txtFiltro, java.awt.BorderLayout.CENTER);

		javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel(new Object[]{"ID", "Nombre del Médico"}, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			} // Tabla no editable
		};
		javax.swing.JTable tablaDoctores = new javax.swing.JTable(modeloTabla);
		javax.swing.JScrollPane scrollTabla = new javax.swing.JScrollPane(tablaDoctores);
		scrollTabla.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 10, 10));

		tablaDoctores.getColumnModel().getColumn(0).setMinWidth(0);
		tablaDoctores.getColumnModel().getColumn(0).setMaxWidth(0);
		tablaDoctores.getColumnModel().getColumn(0).setWidth(0);

		java.lang.Runnable cargarDoctores = () -> {//Función interna para cargar los datos de SQL Server con el filtro
			modeloTabla.setRowCount(0); // Limpiar tabla
			String criterio = txtFiltro.getText().trim();
			String query = "SELECT id_doctor, nombre_completo FROM doctores_remitentes WHERE nombre_completo LIKE ? ORDER BY nombre_completo";

			try (java.sql.Connection con = bioimagen.conexion.Conexion.getConexion(); java.sql.PreparedStatement ps = con.prepareStatement(query)) {

				ps.setString(1, "%" + criterio + "%");
				try (java.sql.ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						modeloTabla.addRow(new Object[]{rs.getInt("id_doctor"), rs.getString("nombre_completo")});
					}
				}
			} catch (java.sql.SQLException e) {
				java.util.logging.Logger.getLogger(this.getName()).log(java.util.logging.Level.SEVERE, null, e);
			}
		};

		txtFiltro.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {//Evento para que busque en tiempo real mientras escriben
			public void insertUpdate(javax.swing.event.DocumentEvent e) {
				cargarDoctores.run();
			}

			public void removeUpdate(javax.swing.event.DocumentEvent e) {
				cargarDoctores.run();
			}

			public void changedUpdate(javax.swing.event.DocumentEvent e) {
				cargarDoctores.run();
			}
		});

		tablaDoctores.addMouseListener(new java.awt.event.MouseAdapter() {//Evento al dar Doble Clic sobre un doctor de la tabla para seleccionarlo
			@Override
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				if (evt.getClickCount() == 2) { // Doble clic
					int fila = tablaDoctores.getSelectedRow();
					if (fila != -1) {
						String nombreDoc = tablaDoctores.getValueAt(fila, 1).toString();
						txtDoctorRemitente.setText(nombreDoc);
						ventanaBuscar.dispose(); // Cierra la ventanita
					}
				}
			}
		});

		ventanaBuscar.add(panelSuperior, java.awt.BorderLayout.NORTH);
		ventanaBuscar.add(scrollTabla, java.awt.BorderLayout.CENTER);

		cargarDoctores.run();// Cargar la lista completa al abrir por primera vez

		ventanaBuscar.setVisible(true);
        }//GEN-LAST:event_btnBuscarDoctorActionPerformed

	private void actualizarTotalCarrito() {
	DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();
	total = 0.0;

	for (int i = 0; i < modelo.getRowCount(); i++) {
		total += Double.parseDouble(modelo.getValueAt(i, 3).toString());
	}

	lblTotal.setText(String.format("Total a Pagar: $%.2f", total).replace("Fi", ""));
}

	private void limpiarFormularioVenta() {
	txtNombrePaciente.setText("");
	txtPeso.setText("");
	txtDoctorRemitente.setText("");
	txtCurp.setText("");
	jdFechaNacimiento.setDate(null);
	jdFechaHoy.setDate(new java.util.Date()); // Resetea a la fecha actual
	txtTelefono.setText("");

	cmbRamas.setSelectedIndex(0);
	cmbAtiende.setSelectedIndex(0);

	DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();// Limpiamos por completo las filas de la tabla del carrito
	modelo.setRowCount(0);

	lblTotal.setText("Total a Pagar: $0.00");// Reseteamos la etiqueta del total
}


        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnAgregarEstudio;
        private javax.swing.JButton btnBuscarDoctor;
        private javax.swing.JButton btnFinalizarVenta;
        private javax.swing.JComboBox<String> cmbAtiende;
        private javax.swing.JComboBox<String> cmbEstudios;
        private javax.swing.JComboBox<String> cmbMetodoPago;
        private javax.swing.JComboBox<String> cmbRamas;
        private javax.swing.JLabel jLabel1;
        private javax.swing.JLabel jLabel2;
        private javax.swing.JLabel jLabel3;
        private javax.swing.JLabel jLabel4;
        private javax.swing.JLabel jLabel5;
        private javax.swing.JLabel jLabel6;
        private javax.swing.JLabel jLabel7;
        private javax.swing.JLabel jLabel8;
        private javax.swing.JPanel jPanel1;
        private javax.swing.JPanel jPanel2;
        private javax.swing.JPanel jPanel3;
        private javax.swing.JPanel jPanel4;
        private javax.swing.JScrollPane jScrollPane1;
        private javax.swing.JSeparator jSeparator1;
        private com.toedter.calendar.JDateChooser jdFechaHoy;
        private com.toedter.calendar.JDateChooser jdFechaNacimiento;
        private javax.swing.JLabel lblTotal;
        private javax.swing.JTable tblCarrito;
        private javax.swing.JTextField txtCurp;
        private javax.swing.JTextField txtDoctorRemitente;
        private javax.swing.JTextField txtNombrePaciente;
        private javax.swing.JTextField txtPeso;
        private javax.swing.JTextField txtTelefono;
        // End of variables declaration//GEN-END:variables
}
