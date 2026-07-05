package bioimagen.interfaces;

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.sql.*;
import bioimagen.conexion.Conexion;
import static javax.swing.JOptionPane.ERROR_MESSAGE;

public class FormHistorialPaciente extends javax.swing.JInternalFrame {

	public FormHistorialPaciente() {
		initComponents();
		iniciarTabla();
	}

	private void iniciarTabla() {
		DefaultTableModel modelo = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modelo.addColumn("Folio");
		modelo.addColumn("Fecha");
		modelo.addColumn("Paciente");
		modelo.addColumn("Estudio");
		modelo.addColumn("Codigo");
		modelo.addColumn("Estatus");
		modelo.addColumn("Observaciones");
		tblHistorial.setModel(modelo);
	}

	@SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jPanel1 = new javax.swing.JPanel();
                jLabel1 = new javax.swing.JLabel();
                txtBusqueda = new javax.swing.JTextField();
                jScrollPane1 = new javax.swing.JScrollPane();
                tblHistorial = new javax.swing.JTable();
                btnHistorial = new javax.swing.JButton();

                setClosable(true);
                setIconifiable(true);
                setMaximizable(true);
                setResizable(true);

                jLabel1.setText("Ingresa el CURP o Nombre del Paciente:");

                tblHistorial.setModel(new javax.swing.table.DefaultTableModel(
                        new Object [][] {
                                {null, null, null, null},
                                {null, null, null, null},
                                {null, null, null, null},
                                {null, null, null, null}
                        },
                        new String [] {
                                "Title 1", "Title 2", "Title 3", "Title 4"
                        }
                ));
                jScrollPane1.setViewportView(tblHistorial);

                btnHistorial.setText("Consultar Historial");
                btnHistorial.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnHistorialActionPerformed(evt);
                        }
                });

                javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
                jPanel1.setLayout(jPanel1Layout);
                jPanel1Layout.setHorizontalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(33, 33, 33)
                                .addComponent(txtBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(99, 99, 99)
                                .addComponent(btnHistorial)
                                .addContainerGap(120, Short.MAX_VALUE))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                );
                jPanel1Layout.setVerticalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(txtBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnHistorial))
                                .addGap(42, 42, 42)
                                .addComponent(jScrollPane1))
                );

                getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed

		String criterio = txtBusqueda.getText().trim(); // Aquí capturas lo que escriban (nombre o CURP)

		if (criterio.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Por favor, ingresa el Nombre o la CURP del paciente.", "Campo vacío", JOptionPane.WARNING_MESSAGE);
			return;
		}

		DefaultTableModel modelo = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modelo.addColumn("Folio");
		modelo.addColumn("Fecha");
		modelo.addColumn("Paciente"); // Sugerencia: agrega esta columna para confirmar de quién es
		modelo.addColumn("Estudio");
		modelo.addColumn("Código");
		modelo.addColumn("Estatus");
		modelo.addColumn("Observaciones");
		tblHistorial.setModel(modelo);

		// =========================================================================
		// NUEVA QUERY: Busca si coincide exactamente con la CURP OR si el nombre 
		// contiene el texto que escribieron (el % ayuda a buscar nombres parciales)
		// =========================================================================
		// Agregamos 'td.observaciones' a la lista del SELECT
		String sql = "SELECT t.folio, t.fecha_hoy, t.nombre_paciente, e.nombre_estudio, td.codigo_estudio, td.estatus, td.observaciones "
			+ "FROM tickets t "
			+ "INNER JOIN ticket_detalles td ON t.id_ticket = td.id_ticket "
			+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
			+ "WHERE t.curp = ? OR t.nombre_paciente LIKE ? "
			+ "ORDER BY t.fecha_hoy DESC";

		try (Connection con = bioimagen.conexion.Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, criterio); // Para la comparación exacta de la CURP
			ps.setString(2, "%" + criterio + "%"); // Para buscar el nombre en cualquier parte del texto

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Object[] fila = new Object[7];
					fila[0] = rs.getString("folio");
					fila[1] = rs.getString("fecha_hoy");
					fila[2] = rs.getString("nombre_paciente");
					fila[3] = rs.getString("nombre_estudio");
					fila[4] = rs.getString("codigo_estudio");
					fila[5] = rs.getString("estatus");

					String obs = rs.getString("observaciones");
					fila[6] = (obs != null && !obs.trim().isEmpty()) ? obs : "Sin observaciones";

					modelo.addRow(fila);
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al consultar el historial del paciente.");
			e.printStackTrace();
		}

        }//GEN-LAST:event_btnHistorialActionPerformed


        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnHistorial;
        private javax.swing.JLabel jLabel1;
        private javax.swing.JPanel jPanel1;
        private javax.swing.JScrollPane jScrollPane1;
        private javax.swing.JTable tblHistorial;
        private javax.swing.JTextField txtBusqueda;
        // End of variables declaration//GEN-END:variables
}
