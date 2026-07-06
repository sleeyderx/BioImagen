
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

	
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;

	public FormConsentrado() {
		initComponents();

		tblVentasMaestro.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				// Validamos que sea DOBLE CLIC
				if (evt.getClickCount() == 2) {
					int filaSeleccionada = tblVentasMaestro.getSelectedRow();
					if (filaSeleccionada != -1) {
						// Recuperamos el ID oculto del ticket (columna 0) y el Folio (columna 1)
						int idTicket = Integer.parseInt(tblVentasMaestro.getModel().getValueAt(filaSeleccionada, 0).toString());
						String folio = tblVentasMaestro.getModel().getValueAt(filaSeleccionada, 1).toString();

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
		modeloDetalle.addColumn("Código Estudio");
		modeloDetalle.addColumn("Nombre del Estudio");
		modeloDetalle.addColumn("Doctora Asignada");
		modeloDetalle.addColumn("Estatus Técnico");
		modeloDetalle.addColumn("Precio Cobrado");

		JTable tblDetalle = new JTable(modeloDetalle);
		JScrollPane scrollPane = new JScrollPane(tblDetalle);
		ventanaDetalle.add(scrollPane);

		String sqlDetalle = "SELECT td.codigo_estudio, e.nombre_estudio, u.nombre, td.estatus, td.precio_congelado "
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

		ventanaDetalle.setVisible(true);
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

                btnConsultar.setText("Consultar");
                btnConsultar.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnConsultarActionPerformed(evt);
                        }
                });

                tblVentasMaestro.setModel(new javax.swing.table.DefaultTableModel(
                        new Object [][] {

                        },
                        new String [] {
                                "Codigo de Estudio", "Nombre de Estudio", "Doctora Asignada", "Estatus Tecnico", "Precio Cobrado"
                        }
                ));
                jScrollPane1.setViewportView(tblVentasMaestro);

                jLabel1.setText("Elegir fecha inicio:");

                jLabel2.setText("Elegir fecha fin:");

                btnReimprimir.setText("Reimprimir Ticket");
                btnReimprimir.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnReimprimirActionPerformed(evt);
                        }
                });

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
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 858, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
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
                                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 537, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(jdFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

		modeloMaestro.addColumn("ID Ticket"); // Oculto o visible, nos servirá para el doble clic
		modeloMaestro.addColumn("Folio");
		modeloMaestro.addColumn("Fecha Venta");
		modeloMaestro.addColumn("Paciente");
		modeloMaestro.addColumn("Método de Pago");
		modeloMaestro.addColumn("Total Pagado");

		tblVentasMaestro.setModel(modeloMaestro);

		tblVentasMaestro.getColumnModel().getColumn(0).setMinWidth(0);
		tblVentasMaestro.getColumnModel().getColumn(0).setMaxWidth(0);
		tblVentasMaestro.getColumnModel().getColumn(0).setPreferredWidth(0);

		String sql = "SELECT id_ticket, folio, fecha_hoy, nombre_paciente, metodo_pago, total_pagar "
			+ "FROM tickets "
			+ "WHERE fecha_hoy BETWEEN ? AND ? "
			+ "ORDER BY fecha_hoy DESC";

		try (Connection con = bioimagen.conexion.Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setTimestamp(1, new java.sql.Timestamp(jdFechaInicio.getDate().getTime()));

			java.util.Calendar calFin = java.util.Calendar.getInstance();
			calFin.setTime(jdFechaFin.getDate());
			calFin.set(java.util.Calendar.HOUR_OF_DAY, 23);
			calFin.set(java.util.Calendar.MINUTE, 59);
			calFin.set(java.util.Calendar.SECOND, 59);
			ps.setTimestamp(2, new java.sql.Timestamp(calFin.getTimeInMillis()));

			try (ResultSet rs = ps.executeQuery()) {
				double granTotal = 0.0;
				int totalVentas = 0;

				while (rs.next()) {
					Object[] fila = new Object[6];
					fila[0] = rs.getInt("id_ticket");
					fila[1] = rs.getString("folio");
					fila[2] = rs.getTimestamp("fecha_hoy");
					fila[3] = rs.getString("nombre_paciente");
					fila[4] = rs.getString("metodo_pago");

					double totalTicket = rs.getDouble("total_pagar");
					fila[5] = "$" + String.format("%.2f", totalTicket);

					granTotal += totalTicket;
					totalVentas++;

					modeloMaestro.addRow(fila);
				}

				if (totalVentas == 0) {
					JOptionPane.showMessageDialog(this, "No se encontraron ventas en el rango seleccionado.", "Sin registros", JOptionPane.INFORMATION_MESSAGE);
				} else {
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar el concentrado de ventas.");
			e.printStackTrace();
		}
        }//GEN-LAST:event_btnConsultarActionPerformed

        private void btnReimprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReimprimirActionPerformed

		int filaSeleccionada = tblVentasMaestro.getSelectedRow(); // Cambia el nombre por el de tu tabla real

		if (filaSeleccionada == -1) {
			javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona una venta de la tabla primero.", "Advertencia", javax.swing.JOptionPane.WARNING_MESSAGE);
			return; // Detenemos la ejecución aquí
		}

		try {
			int idTicketSeleccionado = Integer.parseInt(tblVentasMaestro.getValueAt(filaSeleccionada, 0).toString());

			java.sql.Connection con = bioimagen.conexion.Conexion.getConexion();

			String rutaReporte = "src/main/resources/reportes/BioImagen.jrxml";

			net.sf.jasperreports.engine.JasperReport jasperReport = net.sf.jasperreports.engine.JasperCompileManager.compileReport(rutaReporte);
			java.util.Map<String, Object> parametros = new java.util.HashMap<>();

			parametros.put("PARAM_ID_TICKET", idTicketSeleccionado);

			net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(jasperReport, parametros, con);

			// Mostramos el visor
			net.sf.jasperreports.view.JasperViewer viewer = new net.sf.jasperreports.view.JasperViewer(jasperPrint, false);
			viewer.setTitle("Reimpresión de Recibo - Folio/ID: " + idTicketSeleccionado);
			viewer.setVisible(true);

		} catch (NumberFormatException nfe) {
			javax.swing.JOptionPane.showMessageDialog(this, "Error al leer el ID del ticket de la tabla.", "Error de Datos", javax.swing.JOptionPane.ERROR_MESSAGE);
		} catch (Exception e) {
			javax.swing.JOptionPane.showMessageDialog(this, "Error al generar la reimpresión del PDF: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
		}
        }//GEN-LAST:event_btnReimprimirActionPerformed

        private void btnExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcelActionPerformed

		int filaSeleccionada = tblVentasMaestro.getSelectedRow();
		if (filaSeleccionada == -1) {
			javax.swing.JOptionPane.showMessageDialog(this, "Selecciona una venta primero.");
			return;
		}

		try {
			int idTicketSeleccionado = Integer.parseInt(tblVentasMaestro.getValueAt(filaSeleccionada, 0).toString());

			java.sql.Connection con = bioimagen.conexion.Conexion.getConexion();
			String rutaReporte = "src/main/resources/reportes/BioImagen.jrxml";

			net.sf.jasperreports.engine.JasperReport jasperReport = net.sf.jasperreports.engine.JasperCompileManager.compileReport(rutaReporte);
			java.util.Map<String, Object> parametros = new java.util.HashMap<>();
			parametros.put("PARAM_ID_TICKET", idTicketSeleccionado);

			// Llenamos el reporte con los datos
			net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(jasperReport, parametros, con);

			javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
			fileChooser.setDialogTitle("Guardar Ticket en Excel");
			fileChooser.setSelectedFile(new java.io.File("Ticket_" + idTicketSeleccionado + ".xlsx")); // Nombre por defecto

			int seleccion = fileChooser.showSaveDialog(this);

			if (seleccion == javax.swing.JFileChooser.APPROVE_OPTION) {
				java.io.File archivoDestino = fileChooser.getSelectedFile();

				// Asegurarnos de que termine en .xlsx
				if (!archivoDestino.getName().toLowerCase().endsWith(".xlsx")) {
					archivoDestino = new java.io.File(archivoDestino.getParentFile(), archivoDestino.getName() + ".xlsx");
				}

				//Exportamos usando la ruta exacta que el usuario eligió
				net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter exporter = new net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter();

				exporter.setExporterInput(new net.sf.jasperreports.export.SimpleExporterInput(jasperPrint));
				exporter.setExporterOutput(new net.sf.jasperreports.export.SimpleOutputStreamExporterOutput(archivoDestino));

				net.sf.jasperreports.export.SimpleXlsxReportConfiguration configuration = new net.sf.jasperreports.export.SimpleXlsxReportConfiguration();
				configuration.setOnePagePerSheet(true);
				configuration.setIgnoreGraphics(false);

				configuration.setRemoveEmptySpaceBetweenRows(true);
				configuration.setRemoveEmptySpaceBetweenColumns(true);

				configuration.setWhitePageBackground(false);

				configuration.setDetectCellType(true);
				exporter.setConfiguration(configuration);

				exporter.exportReport();

				javax.swing.JOptionPane.showMessageDialog(this, "¡Excel guardado con éxito!", "Éxito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (Exception e) {
			javax.swing.JOptionPane.showMessageDialog(this, "Error al generar el Excel: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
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
