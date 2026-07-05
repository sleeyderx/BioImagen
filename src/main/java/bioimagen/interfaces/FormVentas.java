package bioimagen.interfaces;

import bioimagen.controlador.TicketDAO;
import java.util.List;
import bioimagen.controlador.EstudioDAO;
import bioimagen.modelo.Estudio;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormVentas extends javax.swing.JInternalFrame {

	bioimagen.modelo.Ticket ticket = new bioimagen.modelo.Ticket();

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
                cmbEstudios.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                cmbEstudiosActionPerformed(evt);
                        }
                });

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
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel7)
                                        .addComponent(btnAgregarEstudio)
                                        .addComponent(cmbRamas, 0, 280, Short.MAX_VALUE)
                                        .addComponent(cmbEstudios, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cmbAtiende, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addContainerGap(220, Short.MAX_VALUE))
                );
                jPanel2Layout.setVerticalGroup(
                        jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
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

                tblCarrito.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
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

                getContentPane().add(jPanel1);

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void cmbRamasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRamasActionPerformed
		if (cmbRamas.getSelectedItem() == null) {
			return;
		}

		String ramaSeleccionada = cmbRamas.getSelectedItem().toString();

		// Si vuelve a poner el indicador por defecto, limpiamos el combo de estudios
		if (ramaSeleccionada.equals("- Seleccionar Rama -")) {
			cmbEstudios.removeAllItems();
			cmbEstudios.addItem("- Selecciona una Rama primero -");
			return;
		}

		// Limpiamos los estudios viejos para cargar los nuevos
		cmbEstudios.removeAllItems();

		// Traemos todos los estudios usando el EstudioDAO que ya tenías hecho
		EstudioDAO estudioDao = new EstudioDAO();
		List<Estudio> todosLosEstudios = estudioDao.listarEstudios();

		int contadorFiltrados = 0;
		for (Estudio est : todosLosEstudios) {
			// Si el estudio pertenece a la rama que seleccionó el usuario, lo agregamos
			if (est.getRamaEstudio().equalsIgnoreCase(ramaSeleccionada)) {

				// =========================================================================
				// NUEVO: Validamos si el código fijo viene vacío o nulo desde la base de datos
				// =========================================================================
				String codFijo = est.getCodigoFijo();
				if (codFijo == null || codFijo.trim().isEmpty()) {
					codFijo = "NORMAL";
				}

				// =========================================================================
				// MODIFICADO: Agregamos el cuarto pedazo " - " + codFijo al final de la cadena
				// =========================================================================
				cmbEstudios.addItem(est.getIdEstudio() + " - " + est.getNombreEstudio() + " - $" + est.getCostoEstudio() + " - " + codFijo);
				contadorFiltrados++;
			}
		}

		// Si no hay estudios registrados en esa rama en tu BD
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

		// =========================================================================
		// MODIFICADO: Ahora dividimos la cadena del estudio en 4 partes posibles
		// =========================================================================
		String[] datosEstudio = cmbEstudios.getSelectedItem().toString().split(" - ");
		String idEstudio = datosEstudio[0];
		String nombreEstudio = datosEstudio[1];
		String precioEstudio = datosEstudio[2].replace("$", ""); // Le quitamos el signo de pesos

		// Si la lista tiene el 4to elemento (índice 3), extraemos el código fijo. Si no, va vacío.
		String codigoFijo = "";
		if (datosEstudio.length >= 4) {
			codigoFijo = datosEstudio[3].trim();
			if (codigoFijo.equalsIgnoreCase("NORMAL")) {
				codigoFijo = ""; // Si le pusiste la etiqueta "NORMAL", la limpiamos para Java
			}
		}

		String ramaEstudio = cmbRamas.getSelectedItem().toString();

		String[] datosAtiende = cmbAtiende.getSelectedItem().toString().split(" - ");
		String idUsuario = datosAtiende[0]; // id_usu de la BD
		String nombreUsuario = datosAtiende[1];

		// Validar que el estudio no esté ya repetido en el carrito actual
		DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();
		for (int i = 0; i < modelo.getRowCount(); i++) {
			if (modelo.getValueAt(i, 0).toString().equals(idEstudio)) {
				JOptionPane.showMessageDialog(this, "Este estudio ya fue agregado al carrito del paciente.", "Estudio Duplicado", JOptionPane.WARNING_MESSAGE);
				return;
			}
		}

		// =========================================================================
		// MODIFICADO: Expandimos el array a 7 elementos para meter el código fijo
		// =========================================================================
		Object[] nuevaFila = new Object[7];
		// =========================================================================
		// CORREGIDO: Alineamos el arreglo con los títulos reales de tu tabla
		// =========================================================================
		nuevaFila[0] = idEstudio;       // Columna 0: ID Estudio
		nuevaFila[1] = nombreEstudio;   // Columna 1: Estudio
		nuevaFila[2] = ramaEstudio;     // Columna 2: Rama
		nuevaFila[3] = precioEstudio;   // Columna 3: Precio ($)
		nuevaFila[4] = idUsuario;       // Columna 4: ID Atiende
		nuevaFila[5] = nombreUsuario;   // Columna 5: Personal que Atiende (¡Ya se verá aquí!)
		nuevaFila[6] = codigoFijo;      // Columna 6: Código Fijo (Se guarda al final de forma segura)

		modelo.addRow(nuevaFila);

		// Actualizar el gran total acumulado abajo
		actualizarTotalCarrito();

        }//GEN-LAST:event_btnAgregarEstudioActionPerformed

	// Pégalo aquí, libre, abajo de tus otros métodos:
	public String generarCodigoEstudio(String nombreEstudio) {
		StringBuilder iniciales = new StringBuilder();
		String[] palabras = nombreEstudio.split(" ");

		for (String palabra : palabras) {
			if (!palabra.trim().isEmpty()) {
				iniciales.append(palabra.trim().toUpperCase().charAt(0));
			}
		}

		java.util.Calendar cal = java.util.Calendar.getInstance();
		int dia = cal.get(java.util.Calendar.DAY_OF_MONTH);
		String diaFormateado = String.format("%02d", dia);

		return iniciales.toString() + diaFormateado;
	}

        private void btnFinalizarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarVentaActionPerformed

		DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();

		// 1. Validaciones básicas de seguridad (Quitamos la del CURP)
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

		// 2. MODIFICACIÓN CURP OPCIONAL: Si ponen algo, validamos los 18 caracteres. Si no, pasa como vacío.
		String curpTexto = txtCurp.getText().trim().toUpperCase();
		if (!curpTexto.isEmpty() && curpTexto.length() != 18) {
			JOptionPane.showMessageDialog(this, "Si ingresas una CURP, debe tener exactamente 18 caracteres.", "Formato Incorrecto", JOptionPane.WARNING_MESSAGE);
			return;
		}
		ticket.setCurp(curpTexto); // Se guarda (ya sea la CURP o un texto vacío "")

		try {
			// OJO: Ya no le ponemos "TEMP". Lo dejamos en blanco porque el DAO calculará el real (ej: FOLIO-00001)
			ticket.setFolio("");
			ticket.setNombrePaciente(txtNombrePaciente.getText().trim());
			ticket.setFechaHoy(jdFechaHoy.getDate());
			ticket.setFechaNacimiento(jdFechaNacimiento.getDate());
			ticket.setPesoPaciente(Integer.parseInt(txtPeso.getText().trim()));
			ticket.setDoctorRemitente(txtDoctorRemitente.getText().trim());

			// Jalamos el método de pago del combobox
			String metodoPago = cmbMetodoPago.getSelectedItem().toString();
			ticket.setMetodoPago(metodoPago);

			// Extraemos el total acumulado que tiene la tabla
			double totalVenta = 0.0;
			for (int i = 0; i < modelo.getRowCount(); i++) {
				totalVenta += Double.parseDouble(modelo.getValueAt(i, 3).toString());
			}
			ticket.setTotalPagar(totalVenta);

			// Llenamos la lista de detalles recorriendo la tabla
			java.util.List<bioimagen.modelo.TicketDetalle> listaDetalles = new java.util.ArrayList<>();

			for (int i = 0; i < modelo.getRowCount(); i++) {
				bioimagen.modelo.TicketDetalle detalle = new bioimagen.modelo.TicketDetalle();

				detalle.setIdEstudio(Integer.parseInt(modelo.getValueAt(i, 0).toString()));
				detalle.setIdUsuario(Integer.parseInt(modelo.getValueAt(i, 4).toString())); // <-- Columna 4: idUsuario
				detalle.setPrecioCongelado(Double.parseDouble(modelo.getValueAt(i, 3).toString()));

				String nombreEstudio = modelo.getValueAt(i, 1).toString();

				// Extraemos de la columna 5 el código fijo que inyectamos en el botón de agregar
				Object valorCodigoFijo = modelo.getValueAt(i, 6);
				String codigoFijo = (valorCodigoFijo != null) ? valorCodigoFijo.toString().trim() : "";

				String codigoFinal = "";
				if (!codigoFijo.isEmpty()) {
					codigoFinal = codigoFijo; // Si es subrogado, hereda su código fijo
				} else {
					codigoFinal = generarCodigoEstudio(nombreEstudio); // Si es normal, se autogenera
				}

				detalle.setCodigoEstudio(codigoFinal);
				listaDetalles.add(detalle);
			}
			ticket.setDetalles(listaDetalles);

			// Mandamos a guardar a SQL Server a través del DAO
			bioimagen.controlador.TicketDAO ticketDao = new bioimagen.controlador.TicketDAO();

			if (ticketDao.guardarVenta(ticket)) {
				// =========================================================================
				// ¡AQUÍ ESTÁ LA MAGIA! Como el DAO modificó el objeto, ticket.getFolio() 
				// ya traerá el folio real consecutivo calculado (ej: FOLIO-00001)
				// =========================================================================
				String mensajeTicket = "====================================\n"
					+ "          CLÍNICA BIOIMAGEN         \n"
					+ "====================================\n"
					+ " FOLIO DE PAGO: " + ticket.getFolio() + "\n" // <-- Mostrará el consecutivo real
					+ " Paciente: " + ticket.getNombrePaciente() + "\n"
					+ " Método de Pago: " + ticket.getMetodoPago() + "\n"
					+ " Total Estudios: " + modelo.getRowCount() + "\n"
					+ "====================================\n"
					+ " TOTAL A PAGAR: $" + String.format("%.2f", totalVenta) + "\n"
					+ "====================================\n"
					+ "¡Venta registrada con éxito en el sistema!";

				JOptionPane.showMessageDialog(this, mensajeTicket, "Ticket de Venta", JOptionPane.INFORMATION_MESSAGE);

				// Limpiamos todo el formulario para la siguiente venta
				limpiarFormularioVenta();

			} else {
				JOptionPane.showMessageDialog(this, "Hubo un error al procesar la transacción en la base de datos.", "Error de Guardado", JOptionPane.ERROR_MESSAGE);
			}

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Por favor, verifica que el peso sea un número entero válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
		}

        }//GEN-LAST:event_btnFinalizarVentaActionPerformed

        private void cmbEstudiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEstudiosActionPerformed
		// TODO add your handling code here:
        }//GEN-LAST:event_cmbEstudiosActionPerformed

	private void actualizarTotalCarrito() {
		DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();
		double total = 0.0;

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

		cmbRamas.setSelectedIndex(0);
		cmbAtiende.setSelectedIndex(0);

		// Limpiamos por completo las filas de la tabla del carrito
		DefaultTableModel modelo = (DefaultTableModel) tblCarrito.getModel();
		modelo.setRowCount(0);

		// Reseteamos la etiqueta del total
		lblTotal.setText("Total a Pagar: $0.00");
	}


        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnAgregarEstudio;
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
        private javax.swing.JPanel jPanel1;
        private javax.swing.JPanel jPanel2;
        private javax.swing.JPanel jPanel3;
        private javax.swing.JPanel jPanel4;
        private javax.swing.JScrollPane jScrollPane1;
        private com.toedter.calendar.JDateChooser jdFechaHoy;
        private com.toedter.calendar.JDateChooser jdFechaNacimiento;
        private javax.swing.JLabel lblTotal;
        private javax.swing.JTable tblCarrito;
        private javax.swing.JTextField txtCurp;
        private javax.swing.JTextField txtDoctorRemitente;
        private javax.swing.JTextField txtNombrePaciente;
        private javax.swing.JTextField txtPeso;
        // End of variables declaration//GEN-END:variables
}
