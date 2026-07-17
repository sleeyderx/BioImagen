package bioimagen.interfaces;

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.sql.*;

public class FormHistorialPaciente extends javax.swing.JInternalFrame {

	private String criterio;
	private String sqlHistorialPaciente;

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
		modelo.addColumn("Doctor que atendio");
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

                jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                jLabel1.setText("Ingresa el CURP o Nombre del Paciente:");

                txtBusqueda.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

                tblHistorial.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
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

                btnHistorial.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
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
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(54, 54, 54)
                                .addComponent(txtBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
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

		criterio = txtBusqueda.getText().trim();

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
		modelo.addColumn("Paciente");
		modelo.addColumn("Estudio");
		modelo.addColumn("Código");
		modelo.addColumn("Doctor que atendio");
		modelo.addColumn("Estatus");
		modelo.addColumn("Observaciones");
		tblHistorial.setModel(modelo);

		sqlHistorialPaciente = "SELECT t.folio, t.fecha_hoy, t.nombre_paciente, e.nombre_estudio, "
			+ "td.codigo_estudio, td.estatus, td.observaciones, u.nombre AS nombre_doctor " //  Jalamos el nombre del doctor con un alias
			+ "FROM tickets t "
			+ "INNER JOIN ticket_detalles td ON t.id_ticket = td.id_ticket "
			+ "INNER JOIN estudios e ON td.id_estudio = e.id_estudio "
			+ "INNER JOIN usuarios u ON td.id_usuario = u.id_usu " //  Conectamos ticket_detalles con usuarios
			+ "WHERE t.curp = ? OR t.nombre_paciente LIKE ? "
			+ "ORDER BY t.fecha_hoy DESC";

		try (Connection con = bioimagen.conexion.Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sqlHistorialPaciente)) {

			ps.setString(1, criterio); // Para la comparación exacta de la CURP
			ps.setString(2, "%" + criterio + "%"); // Para buscar el nombre en cualquier parte del texto

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Object[] fila = new Object[8];
					fila[0] = rs.getString("folio");
					fila[1] = rs.getString("fecha_hoy");
					fila[2] = rs.getString("nombre_paciente");
					fila[3] = rs.getString("nombre_estudio");
					fila[4] = rs.getString("codigo_estudio");
					fila[5] = rs.getString("nombre_doctor");
					fila[6] = rs.getString("estatus");

					String obs = rs.getString("observaciones");
					fila[7] = (obs != null && !obs.trim().isEmpty()) ? obs : "Sin observaciones";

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
