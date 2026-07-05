package bioimagen.interfaces;

public class MenuPrincipal extends javax.swing.JFrame {

	boolean estaAbierta;

	public MenuPrincipal() {
		initComponents();
		setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
		setLocationRelativeTo(null);
	}

	@SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                desktopEscritorio = new javax.swing.JDesktopPane();
                jLabel1 = new javax.swing.JLabel();
                menuBarSuperior = new javax.swing.JMenuBar();
                jMenu1 = new javax.swing.JMenu();
                jMenuItem1 = new javax.swing.JMenuItem();
                jMenu2 = new javax.swing.JMenu();
                jMenuItem2 = new javax.swing.JMenuItem();
                jMenu3 = new javax.swing.JMenu();
                jMenuItem3 = new javax.swing.JMenuItem();
                jMenu4 = new javax.swing.JMenu();
                jMenuItem4 = new javax.swing.JMenuItem();
                btnConsentrado = new javax.swing.JMenu();
                jMenuItem5 = new javax.swing.JMenuItem();

                setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

                desktopEscritorio.setBackground(new java.awt.Color(255, 255, 255));

                jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angel\\OneDrive\\Documentos\\NetBeansProjects\\BioImagen\\src\\main\\java\\bioimagen\\imagenes\\bioimagen.jpg")); // NOI18N

                desktopEscritorio.setLayer(jLabel1, javax.swing.JLayeredPane.DEFAULT_LAYER);

                javax.swing.GroupLayout desktopEscritorioLayout = new javax.swing.GroupLayout(desktopEscritorio);
                desktopEscritorio.setLayout(desktopEscritorioLayout);
                desktopEscritorioLayout.setHorizontalGroup(
                        desktopEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 841, Short.MAX_VALUE)
                );
                desktopEscritorioLayout.setVerticalGroup(
                        desktopEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 463, Short.MAX_VALUE)
                );

                getContentPane().add(desktopEscritorio, java.awt.BorderLayout.CENTER);

                jMenu1.setText("Estudios");

                jMenuItem1.setText("Todos los estudios");
                jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jMenuItem1ActionPerformed(evt);
                        }
                });
                jMenu1.add(jMenuItem1);

                menuBarSuperior.add(jMenu1);

                jMenu2.setText("Solicitudes");
                jMenu2.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jMenu2ActionPerformed(evt);
                        }
                });

                jMenuItem2.setText("Realizar solicitud");
                jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jMenuItem2ActionPerformed(evt);
                        }
                });
                jMenu2.add(jMenuItem2);

                menuBarSuperior.add(jMenu2);

                jMenu3.setText("Atiende");

                jMenuItem3.setText("Pendientes");
                jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jMenuItem3ActionPerformed(evt);
                        }
                });
                jMenu3.add(jMenuItem3);

                menuBarSuperior.add(jMenu3);

                jMenu4.setText("Pacientes");

                jMenuItem4.setText("Historial de Pacientes");
                jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jMenuItem4ActionPerformed(evt);
                        }
                });
                jMenu4.add(jMenuItem4);

                menuBarSuperior.add(jMenu4);

                btnConsentrado.setText("Concentrado");

                jMenuItem5.setText("Historial concentrado");
                jMenuItem5.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jMenuItem5ActionPerformed(evt);
                        }
                });
                btnConsentrado.add(jMenuItem5);

                menuBarSuperior.add(btnConsentrado);

                setJMenuBar(menuBarSuperior);

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed

		estaAbierta = false;

		for (javax.swing.JInternalFrame frame : desktopEscritorio.getAllFrames()) {//Validamos si ya existe para no duplicar
			if (frame instanceof FormEstudios) {
				estaAbierta = true;
				frame.toFront();
				try {
					frame.setSelected(true);
				} catch (java.beans.PropertyVetoException e) {
					e.printStackTrace();
				}
				break;
			}
		}

		if (!estaAbierta) {//Si no está abierta, la creamos y la centramos de forma responsiva
			FormEstudios ventanaHija = new FormEstudios();

			ventanaHija.setSize(600, 450);

			int x = (desktopEscritorio.getWidth() - ventanaHija.getWidth()) / 2;
			int y = (desktopEscritorio.getHeight() - ventanaHija.getHeight()) / 2;

			ventanaHija.setLocation(x, y);

			desktopEscritorio.add(ventanaHija);// Agregamos y mostramos
			ventanaHija.setVisible(true);
		}
        }//GEN-LAST:event_jMenuItem1ActionPerformed

        private void jMenu2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu2ActionPerformed
		// TODO add your handling code here:

        }//GEN-LAST:event_jMenu2ActionPerformed

        private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
		FormVentas ventanaVentas = new FormVentas();

		//La agregamos al contenedor principal 
		desktopEscritorio.add(ventanaVentas);

		int x = (desktopEscritorio.getWidth() - ventanaVentas.getWidth()) / 2;
		int y = (desktopEscritorio.getHeight() - ventanaVentas.getHeight()) / 2;
		ventanaVentas.setLocation(x, y);

		ventanaVentas.setVisible(true);
		ventanaVentas.toFront();
        }//GEN-LAST:event_jMenuItem2ActionPerformed

        private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
		bioimagen.interfaces.FormEstudiosPendientes ventanaPendientes = new bioimagen.interfaces.FormEstudiosPendientes();

		desktopEscritorio.add(ventanaPendientes);

		int x = (desktopEscritorio.getWidth() - ventanaPendientes.getWidth()) / 2;
		int y = (desktopEscritorio.getHeight() - ventanaPendientes.getHeight()) / 2;
		ventanaPendientes.setLocation(x, y);

		ventanaPendientes.setVisible(true);
		ventanaPendientes.toFront();
        }//GEN-LAST:event_jMenuItem3ActionPerformed

        private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed

		bioimagen.interfaces.FormHistorialPaciente ventanaHistorial = new bioimagen.interfaces.FormHistorialPaciente();
		desktopEscritorio.add(ventanaHistorial);

		int x = (desktopEscritorio.getWidth() - ventanaHistorial.getWidth()) / 2;
		int y = (desktopEscritorio.getHeight() - ventanaHistorial.getHeight()) / 2;
		ventanaHistorial.setLocation(x, y);

		ventanaHistorial.setVisible(true);
		ventanaHistorial.toFront();
        }//GEN-LAST:event_jMenuItem4ActionPerformed

        private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
                // TODO add your handling code here:
			bioimagen.interfaces.FormConsentrado ventanaConsen = new bioimagen.interfaces.FormConsentrado();
		desktopEscritorio.add(ventanaConsen);

		int x = (desktopEscritorio.getWidth() - ventanaConsen.getWidth()) / 2;
		int y = (desktopEscritorio.getHeight() - ventanaConsen.getHeight()) / 2;
		ventanaConsen.setLocation(x, y);

		ventanaConsen.setVisible(true);
		ventanaConsen.toFront();
        }//GEN-LAST:event_jMenuItem5ActionPerformed

        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JMenu btnConsentrado;
        private javax.swing.JDesktopPane desktopEscritorio;
        private javax.swing.JLabel jLabel1;
        private javax.swing.JMenu jMenu1;
        private javax.swing.JMenu jMenu2;
        private javax.swing.JMenu jMenu3;
        private javax.swing.JMenu jMenu4;
        private javax.swing.JMenuItem jMenuItem1;
        private javax.swing.JMenuItem jMenuItem2;
        private javax.swing.JMenuItem jMenuItem3;
        private javax.swing.JMenuItem jMenuItem4;
        private javax.swing.JMenuItem jMenuItem5;
        private javax.swing.JMenuBar menuBarSuperior;
        // End of variables declaration//GEN-END:variables
}
