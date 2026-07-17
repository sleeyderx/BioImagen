package bioimagen.interfaces;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class FormConsentrado extends javax.swing.JInternalFrame {

	private Connection con = null;
	private PreparedStatement ps = null;
	private ResultSet rs = null;
	private int filaSeleccionada;
	private int idTicket;
	private String folio;
	private String sqlDetalle;
	private String sqlConsultaConsentrado;
	private double granTotal;
	private int totalVentas;
	private String fechaLimpia;
	private double totalTicket;
	private int seleccion;
	private int idTicketSeleccionado;
	private int numFilaDatos;
	private String sqlExcelDetalles;
	private String nombreArchivo;
	private String fechaComoCadenaEx;
	private String url;
	private String input;
	private String sqlUpdateDetalle;
	private String sqlUpdateTicket;
	private double precioActual;

	public FormConsentrado() {
		initComponents();

		tblVentasMaestro.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				// Validamos que sea DOBLE CLIC
				if (evt.getClickCount() == 2) {
					filaSeleccionada = tblVentasMaestro.getSelectedRow();
					if (filaSeleccionada != -1) {
						// Recuperamos el ID oculto del ticket (columna 0) y el Folio (columna 1)
						idTicket = Integer.parseInt(tblVentasMaestro.getModel().getValueAt(filaSeleccionada, 0).toString());
						folio = tblVentasMaestro.getModel().getValueAt(filaSeleccionada, 1).toString();

						// Llamamos a la función que creará la ventana emergente
						mostrarDetalleVenta(idTicket, folio);
					}
				}
			}
		});
	}

	private void mostrarDetalleVenta(int idTicket, String folio) {

		JDialog ventanaDetalle = new JDialog((java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this), true);
		ventanaDetalle.setTitle("Desglose del Ticket: " + folio);
		ventanaDetalle.setSize(750, 350);
		ventanaDetalle.setLocationRelativeTo(this);

		DefaultTableModel modeloDetalle = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloDetalle.addColumn("Codigo de venta");
		modeloDetalle.addColumn("Nombe de estudio");
		modeloDetalle.addColumn("Quien atendio");
		modeloDetalle.addColumn("Descripcion");
		modeloDetalle.addColumn("Precio por estudio");

		JTable tblDetalle = new JTable(modeloDetalle);
		JScrollPane scrollPane = new JScrollPane(tblDetalle);
		ventanaDetalle.add(scrollPane);

		tblDetalle.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				if (evt.getClickCount() == 2) {
					int filaDesglose = tblDetalle.getSelectedRow();
					if (filaDesglose != -1) {
						try {

							String nombreEstudio = tblDetalle.getValueAt(filaDesglose, 1).toString();
							String precioString = tblDetalle.getValueAt(filaDesglose, 4).toString().replace("$", "").replace(",", "");
							double precioActual = Double.parseDouble(precioString);

							// Pedimos el monto extra
							input = JOptionPane.showInputDialog(ventanaDetalle,
								"Estudio: " + nombreEstudio + "\nPrecio actual: $" + precioActual
								+ "\n\n¿Cuánto monto EXTRA deseas agregar?",
								"Agregar Costo Extra", JOptionPane.QUESTION_MESSAGE);

							if (input != null && !input.trim().isEmpty()) {
								double montoExtra = Double.parseDouble(input);
								if (montoExtra <= 0) {
									JOptionPane.showMessageDialog(ventanaDetalle, "El monto debe ser mayor a cero.");
									return;
								}

								double nuevoPrecio = precioActual + montoExtra;

								try (Connection con = bioimagen.conexion.Conexion.getConexion()) {

									//  Actualizar el precio del estudio en ticket_detalles
									sqlUpdateDetalle = "UPDATE ticket_detalles SET precio_congelado = ? "
										+ "FROM ticket_detalles td "
										+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
										+ "WHERE td.id_ticket = ? AND e.nombre_estudio = ?";
									try (PreparedStatement psDetalle = con.prepareStatement(sqlUpdateDetalle)) {
										psDetalle.setDouble(1, nuevoPrecio);
										psDetalle.setInt(2, idTicket);
										psDetalle.setString(3, nombreEstudio);
										psDetalle.executeUpdate();
									}

									sqlUpdateTicket = "UPDATE tickets SET total_pagar = "
										+ "(SELECT SUM(precio_congelado) FROM ticket_detalles WHERE id_ticket = ?) "
										+ "WHERE id_ticket = ?";
									try (PreparedStatement psTicket = con.prepareStatement(sqlUpdateTicket)) {
										psTicket.setInt(1, idTicket);
										psTicket.setInt(2, idTicket);
										psTicket.executeUpdate();
									}
								}

								JOptionPane.showMessageDialog(ventanaDetalle, "¡Precio actualizado correctamente!");

								modeloDetalle.setValueAt("$" + String.format("%.2f", nuevoPrecio), filaDesglose, 4);
							}
						} catch (NumberFormatException e) {
							JOptionPane.showMessageDialog(ventanaDetalle, "Por favor, ingresa solo números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
						} catch (Exception ex) {
							JOptionPane.showMessageDialog(ventanaDetalle, "Error en BD: " + ex.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});

		sqlDetalle = "SELECT td.codigo_estudio, e.nombre_estudio, u.nombre, td.estatus, td.precio_congelado "
			+ "FROM ticket_detalles td "
			+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
			+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu "
			+ "WHERE td.id_ticket = ?";

		try (Connection con = bioimagen.conexion.Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sqlDetalle)) {

			ps.setInt(1, idTicket);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Object[] fila = new Object[5];
					fila[0] = rs.getString("codigo_estudio");
					fila[1] = rs.getString("nombre_estudio");
					fila[2] = rs.getString("nombre");
					fila[3] = rs.getString("estatus");
					fila[4] = "$" + String.format("%.2f", rs.getDouble("precio_congelado"));

					modeloDetalle.addRow(fila);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar los detalles del ticket.");
			e.printStackTrace();
		}

		ventanaDetalle.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

		// Finalmente, mostramos la ventana 
		ventanaDetalle.setVisible(true);

		btnConsultarActionPerformed(null);
	}

	@SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jPanel1 = new javax.swing.JPanel();
                jdFechaInicio = new com.toedter.calendar.JDateChooser();
                btnConsultar = new javax.swing.JButton();
                jScrollPane1 = new javax.swing.JScrollPane();
                tblVentasMaestro = new javax.swing.JTable();
                jLabel1 = new javax.swing.JLabel();
                jdFechaFin = new com.toedter.calendar.JDateChooser();
                jLabel2 = new javax.swing.JLabel();
                btnReimprimir = new javax.swing.JButton();
                btnExcel = new javax.swing.JButton();

                setClosable(true);
                setIconifiable(true);
                setMaximizable(true);
                setResizable(true);

                btnConsultar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                btnConsultar.setText("Consultar");
                btnConsultar.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnConsultarActionPerformed(evt);
                        }
                });

                tblVentasMaestro.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                tblVentasMaestro.setModel(new javax.swing.table.DefaultTableModel(
                        new Object [][] {

                        },
                        new String [] {
                                "Folio", "Fecha venta", "Paciente", "Metodo de Pago", "Total Pagado"
                        }
                ));
                jScrollPane1.setViewportView(tblVentasMaestro);

                jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel1.setText("Elegir fecha inicio:");

                jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel2.setText("Elegir fecha fin:");

                btnReimprimir.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                btnReimprimir.setText("Reimprimir Ticket");
                btnReimprimir.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnReimprimirActionPerformed(evt);
                        }
                });

                btnExcel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                btnExcel.setText("Excel");
                btnExcel.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnExcelActionPerformed(evt);
                        }
                });

                javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
                jPanel1.setLayout(jPanel1Layout);
                jPanel1Layout.setHorizontalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 128, Short.MAX_VALUE)
                                        .addComponent(jdFechaInicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(72, 72, 72)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel2)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jdFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(65, 65, 65)
                                                .addComponent(btnConsultar)
                                                .addGap(62, 62, 62)
                                                .addComponent(btnReimprimir)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(btnExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap())
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 858, Short.MAX_VALUE)
                );
                jPanel1Layout.setVerticalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(jLabel2))
                                .addGap(1, 1, 1)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                                .addComponent(btnConsultar)
                                                                .addComponent(btnReimprimir)
                                                                .addComponent(btnExcel))
                                                        .addComponent(jdFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 537, Short.MAX_VALUE))
                                        .addComponent(jdFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())
                );

                javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
                getContentPane().setLayout(layout);
                layout.setHorizontalGroup(
                        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
                );
                layout.setVerticalGroup(
                        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                );

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
		if (jdFechaInicio.getDate() == null || jdFechaFin.getDate() == null) {
			JOptionPane.showMessageDialog(this, "Por favor, selecciona un rango de fechas válido.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
			return;
		}

		DefaultTableModel modeloMaestro = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		modeloMaestro.addColumn("ID Ticket"); // Oculto para el doble clic
		modeloMaestro.addColumn("Folio");
		modeloMaestro.addColumn("Fecha Venta");
		modeloMaestro.addColumn("Paciente");
		modeloMaestro.addColumn("Método de Pago");
		modeloMaestro.addColumn("Total Pagado");
		modeloMaestro.addColumn("Registrado Por");

		tblVentasMaestro.setModel(modeloMaestro);

		tblVentasMaestro.getColumnModel().getColumn(0).setMinWidth(0);
		tblVentasMaestro.getColumnModel().getColumn(0).setMaxWidth(0);
		tblVentasMaestro.getColumnModel().getColumn(0).setPreferredWidth(0);

		sqlConsultaConsentrado = "SELECT t.id_ticket, t.folio, t.fecha_hoy, t.nombre_paciente, t.metodo_pago, t.total_pagar, u.nombre AS registrado_por "
			+ "FROM tickets t "
			+ "LEFT JOIN usuarios u ON t.id_usuario_registro = u.id_usu "
			+ "WHERE t.fecha_hoy BETWEEN ? AND ? "
			+ "ORDER BY t.fecha_hoy DESC";

		try (Connection con = bioimagen.conexion.Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sqlConsultaConsentrado)) {

			ps.setTimestamp(1, new java.sql.Timestamp(jdFechaInicio.getDate().getTime()));

			java.util.Calendar calFin = java.util.Calendar.getInstance();
			calFin.setTime(jdFechaFin.getDate());
			calFin.set(java.util.Calendar.HOUR_OF_DAY, 23);
			calFin.set(java.util.Calendar.MINUTE, 59);
			calFin.set(java.util.Calendar.SECOND, 59);
			ps.setTimestamp(2, new java.sql.Timestamp(calFin.getTimeInMillis()));

			try (ResultSet rs = ps.executeQuery()) {
				granTotal = 0.0;
				totalVentas = 0;

				java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");

				while (rs.next()) {

					java.sql.Date fechaSql = rs.getDate("fecha_hoy");

					fechaLimpia = "";
					if (fechaSql != null) {
						fechaLimpia = sdf.format(fechaSql);
					}

					Object[] fila = new Object[7];
					fila[0] = rs.getInt("id_ticket");
					fila[1] = rs.getString("folio");
					fila[2] = fechaLimpia;
					fila[3] = rs.getString("nombre_paciente");
					fila[4] = rs.getString("metodo_pago");

					totalTicket = rs.getDouble("total_pagar");
					fila[5] = "$" + String.format("%.2f", totalTicket);

					fila[6] = rs.getString("registrado_por");

					granTotal += totalTicket;
					totalVentas++;

					modeloMaestro.addRow(fila);
				}

				if (totalVentas == 0) {
					JOptionPane.showMessageDialog(this, "No se encontraron ventas en el rango seleccionado.", "Sin registros", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar el concentrado de ventas.");
			e.printStackTrace();
		}
        }//GEN-LAST:event_btnConsultarActionPerformed

        private void btnReimprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReimprimirActionPerformed

		filaSeleccionada = tblVentasMaestro.getSelectedRow();

		if (filaSeleccionada == -1) {
			javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona una venta de la tabla primero.", "Advertencia", javax.swing.JOptionPane.WARNING_MESSAGE);
			return; // Detenemos la ejecución aquí
		}

		try {
			int idTicketSeleccionado = Integer.parseInt(tblVentasMaestro.getValueAt(filaSeleccionada, 0).toString());
			java.sql.Connection con = bioimagen.conexion.Conexion.getConexion();
			java.io.InputStream rutaReporte = getClass().getResourceAsStream("/reportes/BioImagen.jrxml");

			if (rutaReporte == null) {
				javax.swing.JOptionPane.showMessageDialog(this, "No se encontró el archivo del reporte dentro del sistema.", "Error de Reporte", javax.swing.JOptionPane.ERROR_MESSAGE);
				return;
			}

			net.sf.jasperreports.engine.JasperReport jasperReport = net.sf.jasperreports.engine.JasperCompileManager.compileReport(rutaReporte);
			java.util.Map<String, Object> parametros = new java.util.HashMap<>();
			parametros.put("PARAM_ID_TICKET", idTicketSeleccionado);
			net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(jasperReport, parametros, con);

			// Ventana (JDialog) personalizada
			javax.swing.JDialog ventanaVistaPrevia = new javax.swing.JDialog((java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this), "Reimpresión de Recibo - Folio/ID: " + idTicketSeleccionado, true);
			ventanaVistaPrevia.setSize(900, 700);
			ventanaVistaPrevia.setLocationRelativeTo(this); // Centrar con tu ventana actual
			ventanaVistaPrevia.setLayout(new java.awt.BorderLayout());

			net.sf.jasperreports.swing.JRViewer visorJasper = new net.sf.jasperreports.swing.JRViewer(jasperPrint);

			visorJasper.getComponent(0).setVisible(false);

			javax.swing.JPanel panelAbajo = new javax.swing.JPanel();
			panelAbajo.setBackground(new java.awt.Color(50, 50, 50)); // Color gris oscuro elegante

			javax.swing.JButton btnImprimir = new javax.swing.JButton(" IMPRIMIR RECIBO");
			btnImprimir.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
			btnImprimir.setBackground(new java.awt.Color(0, 153, 51)); // Verde
			btnImprimir.setForeground(java.awt.Color.BLACK); // Texto blanco

			// Acción del botón para forzar el NA_LETTER
			btnImprimir.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					try {
						net.sf.jasperreports.engine.export.JRPrintServiceExporter exporter = new net.sf.jasperreports.engine.export.JRPrintServiceExporter();
						exporter.setExporterInput(new net.sf.jasperreports.export.SimpleExporterInput(jasperPrint));

						net.sf.jasperreports.export.SimplePrintServiceExporterConfiguration config = new net.sf.jasperreports.export.SimplePrintServiceExporterConfiguration();

						javax.print.attribute.PrintRequestAttributeSet printAttributes = new javax.print.attribute.HashPrintRequestAttributeSet();
						printAttributes.add(javax.print.attribute.standard.MediaSizeName.NA_LETTER);

						config.setPrintRequestAttributeSet(printAttributes);
						config.setDisplayPrintDialog(true); // Ventana para elegir la impresora
						config.setDisplayPageDialog(false); // Apagamos la ventana de márgenes para que no estorbe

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

		} catch (NumberFormatException nfe) {
			javax.swing.JOptionPane.showMessageDialog(this, "Error al leer el ID del ticket de la tabla.", "Error de Datos", javax.swing.JOptionPane.ERROR_MESSAGE);
		} catch (Exception e) {
			javax.swing.JOptionPane.showMessageDialog(this, "Error al generar la reimpresión del PDF: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
        }//GEN-LAST:event_btnReimprimirActionPerformed

        private void btnExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcelActionPerformed

		if (jdFechaInicio.getDate() == null || jdFechaFin.getDate() == null) {
			javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona un rango de fechas válido antes de exportar.", "Fechas Incompletas", javax.swing.JOptionPane.WARNING_MESSAGE);
			return;
		}

		org.apache.poi.ss.usermodel.Workbook book = new org.apache.poi.xssf.usermodel.XSSFWorkbook(); // CREAMOS EL LIBRO
		org.apache.poi.ss.usermodel.Sheet sheet = book.createSheet("Hoja 1"); // CREAMOS LA HOJA 1 DEL LIBRO

		org.apache.poi.ss.usermodel.Row fila0, fila1, fila2, fila3, fila4, filaDatosConsulta;
		org.apache.poi.ss.usermodel.Cell A1, A2, A3, A4, celdaEnzabezado, celdaDatosConsulta;
		org.apache.poi.ss.usermodel.Font fuenteA1, fuenteA2, fuenteA3;
		org.apache.poi.ss.usermodel.CellStyle estiloTituloA1, estiloTituloA2, estiloTituloA3, estiloTituloA4, estiloCabecera, estiloMoneda;

		try {
			fila0 = sheet.createRow(0);
			A1 = fila0.createCell(0);
			fuenteA1 = book.createFont();
			fuenteA1.setFontName("Calibri");
			fuenteA1.setBold(true);
			fuenteA1.setFontHeightInPoints((short) 18);
			fuenteA1.setColor(org.apache.poi.ss.usermodel.IndexedColors.BLACK.getIndex());
			estiloTituloA1 = book.createCellStyle();
			estiloTituloA1.setFont(fuenteA1);
			A1.setCellStyle(estiloTituloA1);
			A1.setCellValue("BIOIMAGEN");

			// SUBTITULO FILA 1
			fila1 = sheet.createRow(1);
			A2 = fila1.createCell(0);
			fuenteA2 = book.createFont();
			fuenteA2.setFontName("Calibri");
			fuenteA2.setBold(true);
			fuenteA2.setFontHeightInPoints((short) 12);
			estiloTituloA2 = book.createCellStyle();
			estiloTituloA2.setFont(fuenteA2);
			A2.setCellStyle(estiloTituloA2);
			A2.setCellValue("Clínica de Diagnóstico Médico por Imagen");

			// SEGUNDA FILA
			fila2 = sheet.createRow(2);
			A3 = fila2.createCell(0);
			estiloTituloA3 = book.createCellStyle();
			estiloTituloA3.setFont(fuenteA2);
			A3.setCellStyle(estiloTituloA3);
			A3.setCellValue("Sistema de Control de Ventas");

			// TERCERA FILA
			fila3 = sheet.createRow(3);
			A4 = fila3.createCell(0);
			estiloTituloA4 = book.createCellStyle();
			estiloTituloA4.setFont(fuenteA2);
			A4.setCellStyle(estiloTituloA4);
			A4.setCellValue("Reporte Detallado de Estudios");

			String[] cabecera = new String[]{"FOLIO", "FEC REGISTRO", "DR. REMITENTE", "PACIENTE", "RAMA ESTUDIO", "ESTUDIO REALIZADO", "COSTO ESTUDIO", "DOCTOR ASIGNADO", "METODO PAGO"};

			fila4 = sheet.createRow(4); // CREAMOS LA FILA 4 PARA LOS ENCABEZADOS

			fuenteA3 = book.createFont();
			fuenteA3.setFontName("Calibri");
			fuenteA3.setColor(org.apache.poi.ss.usermodel.IndexedColors.WHITE.getIndex()); // Letra blanca
			estiloCabecera = book.createCellStyle();
			estiloCabecera.setFont(fuenteA3);
			estiloCabecera.setFillForegroundColor(org.apache.poi.ss.usermodel.IndexedColors.BLACK.getIndex()); // Fondo Negro
			estiloCabecera.setFillPattern(org.apache.poi.ss.usermodel.FillPatternType.SOLID_FOREGROUND);

			for (int i = 0; i < cabecera.length; i++) {
				celdaEnzabezado = fila4.createCell(i);
				celdaEnzabezado.setCellStyle(estiloCabecera);
				celdaEnzabezado.setCellValue(cabecera[i]);
			}

			estiloMoneda = book.createCellStyle();
			org.apache.poi.ss.usermodel.DataFormat formato = book.createDataFormat();
			estiloMoneda.setDataFormat(formato.getFormat("$#,##0.00"));

			numFilaDatos = 5; // Empezamos los datos en la fila 5

			sqlExcelDetalles = "SELECT t.folio, t.fecha_hoy, t.doctor_remitente, t.nombre_paciente, e.rama_estudio, e.nombre_estudio, "
				+ "td.precio_congelado AS precio_estudio, u.nombre AS doctor_asignado, t.metodo_pago "
				+ "FROM tickets t "
				+ "INNER JOIN ticket_detalles td ON t.id_ticket = td.id_ticket "
				+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
				+ "LEFT JOIN usuarios u ON td.id_usuario = u.id_usu " // Conexión con los usuarios internos de la clínica
				+ "WHERE t.fecha_hoy BETWEEN ? AND ? "
				+ "ORDER BY t.folio DESC, e.nombre_estudio ASC";

			try (java.sql.Connection con = bioimagen.conexion.Conexion.getConexion(); java.sql.PreparedStatement psExcel = con.prepareStatement(sqlExcelDetalles)) {

				psExcel.setTimestamp(1, new java.sql.Timestamp(jdFechaInicio.getDate().getTime()));
				psExcel.setTimestamp(2, new java.sql.Timestamp(jdFechaFin.getDate().getTime()));

				try (java.sql.ResultSet rsExcel = psExcel.executeQuery()) {
					int numCol = rsExcel.getMetaData().getColumnCount(); // Cantidad de columnas (9)

					while (rsExcel.next()) {
						filaDatosConsulta = sheet.createRow(numFilaDatos);

						for (int a = 0; a < numCol; a++) {
							celdaDatosConsulta = filaDatosConsulta.createCell(a);

							if (a == 6) {
								celdaDatosConsulta.setCellValue(rsExcel.getDouble(a + 1));
								celdaDatosConsulta.setCellStyle(estiloMoneda);
							} else {
								// Para textos y fechas
								Object valor = rsExcel.getObject(a + 1);
								celdaDatosConsulta.setCellValue(valor != null ? valor.toString().trim() : "");
							}
						}
						numFilaDatos++;
					}
				}
			}

			for (int i = 0; i < cabecera.length; i++) {
				sheet.autoSizeColumn(i);
			}

			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HHmmss");
			fechaComoCadenaEx = sdf.format(new java.util.Date());
			nombreArchivo = "Reporte Ventas Detallado " + fechaComoCadenaEx + ".xlsx";

			try (java.io.FileOutputStream fileOut = new java.io.FileOutputStream(nombreArchivo)) {
				book.write(fileOut);
				fileOut.close();

				javax.swing.JOptionPane.showMessageDialog(null, "¡ DESCARGA EXITOSA !");

				java.io.File dir = new java.io.File(".");
				url = dir.getCanonicalPath() + "\\" + nombreArchivo;

				ProcessBuilder p = new ProcessBuilder();
				p.command("cmd.exe", "/c", url);
				p.start();
			}

		} catch (java.io.FileNotFoundException ex) {
			java.util.logging.Logger.getLogger(this.getClass().getName()).log(java.util.logging.Level.SEVERE, null, ex);
			javax.swing.JOptionPane.showMessageDialog(null, "¡ OCURRIO UN ERROR !" + ex);
		} catch (java.io.IOException ex) {
			javax.swing.JOptionPane.showMessageDialog(null, "¡ OCURRIO UN ERROR !" + ex);
		} catch (java.sql.SQLException ex) {
			javax.swing.JOptionPane.showMessageDialog(null, "Error en la Base de Datos al generar reporte: " + ex.getMessage(), "Error SQL", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
        }//GEN-LAST:event_btnExcelActionPerformed


        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnConsultar;
        private javax.swing.JButton btnExcel;
        private javax.swing.JButton btnReimprimir;
        private javax.swing.JLabel jLabel1;
        private javax.swing.JLabel jLabel2;
        private javax.swing.JPanel jPanel1;
        private javax.swing.JScrollPane jScrollPane1;
        private com.toedter.calendar.JDateChooser jdFechaFin;
        private com.toedter.calendar.JDateChooser jdFechaInicio;
        private javax.swing.JTable tblVentasMaestro;
        // End of variables declaration//GEN-END:variables
}
