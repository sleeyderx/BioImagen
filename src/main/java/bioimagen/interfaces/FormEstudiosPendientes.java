package bioimagen.interfaces;

import bioimagen.controlador.EstudiosPendientesDAO;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormEstudiosPendientes extends javax.swing.JInternalFrame {


	private String usuarioLogueado;
	private int filaSeleccionada;
	private int respuesta;
	private String observaciones;
	private int idDetalle;
	private String folioTicket;

	public FormEstudiosPendientes() {
		initComponents();
		iniciarTablaEstudios();

		 usuarioLogueado = bioimagen.modelo.Sesion.getUsuarioLogin();

		txtUsuarioBusqueda.setText(usuarioLogueado);

		if (!usuarioLogueado.equalsIgnoreCase("admin")) {
			txtUsuarioBusqueda.setEditable(false);
			consultarEstudios(); // Dispara la búsqueda automática de sus puros pendientes
		}
	}

	public void iniciarTablaEstudios() {
		DefaultTableModel modelo = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		modelo.addColumn("ID Detalle");
		modelo.addColumn("Folio Ticket");
		modelo.addColumn("Paciente");
		modelo.addColumn("Estudio a Realizar");
		modelo.addColumn("Rama Médica");
		modelo.addColumn("Asignado A");
		modelo.addColumn("Estatus"); // <-- ASEGÚRATE DE QUE ESTA LÍNEA ESTÉ AQUÍ

		tblEstudios.setModel(modelo);

		tblEstudios.getColumnModel().getColumn(0).setMinWidth(0);
		tblEstudios.getColumnModel().getColumn(0).setMaxWidth(0);
		tblEstudios.getColumnModel().getColumn(0).setPreferredWidth(0);
	}

	@SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jPanel1 = new javax.swing.JPanel();
                jPanel2 = new javax.swing.JPanel();
                jLabel2 = new javax.swing.JLabel();
                btnConsultar = new javax.swing.JButton();
                txtUsuarioBusqueda = new javax.swing.JTextField();
                jScrollPane1 = new javax.swing.JScrollPane();
                tblEstudios = new javax.swing.JTable();
                jPanel3 = new javax.swing.JPanel();
                btnMarcarRealizado = new javax.swing.JButton();

                setClosable(true);
                setIconifiable(true);
                setMaximizable(true);
                setResizable(true);

                jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Filtro de Estudios Pendientes"));
                jPanel1.setLayout(new java.awt.BorderLayout());

                jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                jLabel2.setText("Nombre de Usuario:");

                btnConsultar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                btnConsultar.setText("Consultar");
                btnConsultar.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnConsultarActionPerformed(evt);
                        }
                });

                txtUsuarioBusqueda.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

                javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
                jPanel2.setLayout(jPanel2Layout);
                jPanel2Layout.setHorizontalGroup(
                        jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                                .addComponent(txtUsuarioBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(75, 75, 75)
                                                .addComponent(btnConsultar))
                                        .addComponent(jLabel2))
                                .addContainerGap(360, Short.MAX_VALUE))
                );
                jPanel2Layout.setVerticalGroup(
                        jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtUsuarioBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnConsultar))
                                .addContainerGap(27, Short.MAX_VALUE))
                );

                jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

                tblEstudios.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                tblEstudios.setModel(new javax.swing.table.DefaultTableModel(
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
                jScrollPane1.setViewportView(tblEstudios);

                jPanel1.add(jScrollPane1, java.awt.BorderLayout.CENTER);

                btnMarcarRealizado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                btnMarcarRealizado.setText("Marcar Como Realizado");
                btnMarcarRealizado.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnMarcarRealizadoActionPerformed(evt);
                        }
                });

                javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
                jPanel3.setLayout(jPanel3Layout);
                jPanel3Layout.setHorizontalGroup(
                        jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(47, 47, 47)
                                .addComponent(btnMarcarRealizado)
                                .addContainerGap(531, Short.MAX_VALUE))
                );
                jPanel3Layout.setVerticalGroup(
                        jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addComponent(btnMarcarRealizado)
                                .addContainerGap(38, Short.MAX_VALUE))
                );

                jPanel1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

                getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
		consultarEstudios();
        }//GEN-LAST:event_btnConsultarActionPerformed

        private void btnMarcarRealizadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMarcarRealizadoActionPerformed

		 filaSeleccionada = tblEstudios.getSelectedRow();

		if (filaSeleccionada == -1) {
			JOptionPane.showMessageDialog(this, "Por favor, selecciona de la tabla el estudio que deseas marcar como completado.", "Selecciona una fila", JOptionPane.WARNING_MESSAGE);
			return;
		}

		 respuesta = JOptionPane.showConfirmDialog(this, "¿Estás seguro de marcar este estudio como Realizado?", "Confirmar Acción", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

		if (respuesta == JOptionPane.YES_OPTION) {
			observaciones = JOptionPane.showInputDialog(this, "Escribe una breve descripción del procedimiento (si todo salió bien, complicaciones, notas técnicas, etc.):", "Observaciones del Estudio", JOptionPane.PLAIN_MESSAGE);

			if (observaciones == null) {
				return;
			}

			 idDetalle = Integer.parseInt(tblEstudios.getValueAt(filaSeleccionada, 0).toString());
			 folioTicket = tblEstudios.getValueAt(filaSeleccionada, 1).toString();

			EstudiosPendientesDAO dao = new EstudiosPendientesDAO();
			if (dao.actualizarEstatusConObservaciones(idDetalle, observaciones.trim())) {
				JOptionPane.showMessageDialog(this, "Estudio del ticket " + folioTicket + " completado y registrado con éxito.", "Proceso Completado", JOptionPane.INFORMATION_MESSAGE);
				consultarEstudios(); // Refrescamos la tabla
			} else {
				JOptionPane.showMessageDialog(this, "Hubo un problema al actualizar el estado en la base de datos.", "Error de Sistema", JOptionPane.ERROR_MESSAGE);
			}
		}

        }//GEN-LAST:event_btnMarcarRealizadoActionPerformed

	private void consultarEstudios() {
		DefaultTableModel modelo = (DefaultTableModel) tblEstudios.getModel();
		modelo.setRowCount(0);

		bioimagen.controlador.EstudiosPendientesDAO dao = new bioimagen.controlador.EstudiosPendientesDAO();

		// Recuperamos quién está logueado en el sistema y qué hay escrito en la caja de texto
		String usuarioLogueado = bioimagen.modelo.Sesion.getUsuarioLogin();
		String terminoBusqueda = txtUsuarioBusqueda.getText().trim();

		java.util.List<String[]> datos = dao.obtenerEstudiosFiltrados(usuarioLogueado, terminoBusqueda);

		for (String[] fila : datos) {
			modelo.addRow(fila);
		}
	}


        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnConsultar;
        private javax.swing.JButton btnMarcarRealizado;
        private javax.swing.JLabel jLabel2;
        private javax.swing.JPanel jPanel1;
        private javax.swing.JPanel jPanel2;
        private javax.swing.JPanel jPanel3;
        private javax.swing.JScrollPane jScrollPane1;
        private javax.swing.JTable tblEstudios;
        private javax.swing.JTextField txtUsuarioBusqueda;
        // End of variables declaration//GEN-END:variables
}
