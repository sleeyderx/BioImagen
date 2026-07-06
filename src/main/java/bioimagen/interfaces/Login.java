package bioimagen.interfaces;

import javax.swing.JOptionPane;

public class Login extends javax.swing.JFrame {

	public Login() {
		initComponents();
		this.setLocationRelativeTo(null);
		//txtUsuario.requestFocusInWindow();
	}

	@SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jPanel3 = new javax.swing.JPanel();
                jPanel1 = new javax.swing.JPanel();
                jLabel1 = new javax.swing.JLabel();
                txtUsuario = new javax.swing.JTextField();
                btnIngresar = new javax.swing.JButton();
                txtPassword = new javax.swing.JPasswordField();

                setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

                jPanel3.setBackground(new java.awt.Color(0, 102, 102));
                jPanel3.setLayout(new java.awt.GridBagLayout());

                jPanel1.setBackground(new java.awt.Color(255, 255, 255));

                jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\angel\\OneDrive\\Documentos\\NetBeansProjects\\BioImagen\\src\\main\\java\\bioimagen\\imagenes\\bioimagen.jpg")); // NOI18N

                txtUsuario.setText("Usuario");
                txtUsuario.addFocusListener(new java.awt.event.FocusAdapter() {
                        public void focusGained(java.awt.event.FocusEvent evt) {
                                txtUsuarioFocusGained(evt);
                        }
                        public void focusLost(java.awt.event.FocusEvent evt) {
                                txtUsuarioFocusLost(evt);
                        }
                });
                txtUsuario.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                txtUsuarioActionPerformed(evt);
                        }
                });

                btnIngresar.setBackground(new java.awt.Color(0, 102, 102));
                btnIngresar.setForeground(new java.awt.Color(255, 255, 255));
                btnIngresar.setText("INGRESAR");
                btnIngresar.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnIngresarActionPerformed(evt);
                        }
                });

                txtPassword.setText("123456789");
                txtPassword.addFocusListener(new java.awt.event.FocusAdapter() {
                        public void focusGained(java.awt.event.FocusEvent evt) {
                                txtPasswordFocusGained(evt);
                        }
                        public void focusLost(java.awt.event.FocusEvent evt) {
                                txtPasswordFocusLost(evt);
                        }
                });
                txtPassword.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                txtPasswordActionPerformed(evt);
                        }
                });

                javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
                jPanel1.setLayout(jPanel1Layout);
                jPanel1Layout.setHorizontalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 775, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(21, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnIngresar)
                                .addGap(368, 368, 368))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtUsuario)
                                        .addComponent(txtPassword, javax.swing.GroupLayout.DEFAULT_SIZE, 213, Short.MAX_VALUE))
                                .addGap(296, 296, 296))
                );
                jPanel1Layout.setVerticalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                                .addComponent(btnIngresar)
                                .addGap(36, 36, 36))
                );

                jPanel3.add(jPanel1, new java.awt.GridBagConstraints());

                getContentPane().add(jPanel3, java.awt.BorderLayout.CENTER);

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed

		String curp = txtUsuario.getText().trim().toUpperCase(); // Usamos .toUpperCase() para que el CURP siempre se envíe en mayúsculas a la BD
		String password = String.valueOf(txtPassword.getPassword()); // Obtener los datos de los campos de texto

		if (curp.isEmpty() || password.isEmpty()) { // Validación antes de ir a la db
			JOptionPane.showMessageDialog(this, "Por favor, llena todos los campos.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
			return;
		}

		bioimagen.controlador.UsuarioDAO dao = new bioimagen.controlador.UsuarioDAO(); // Llamar al método del DAO
		bioimagen.modelo.Usuario trabajador = dao.login(curp, password);

		if (trabajador != null) { // Evaluar el resultado

			bioimagen.modelo.Sesion.conectarUsuario(
				trabajador.getIdUsu(), // Extrae el ID del usuario
				trabajador.getUsuario(), // Extrae la CURP/Usuario 
				trabajador.getNombre(), // Extrae el Nombre completo
				trabajador.getCargo() // Extrae el Cargo ("Asistente", "Técnica de RX", etc.)
			);
			// ======================================================================

			// Abre la ventana principal
			MenuPrincipal menu = new MenuPrincipal();
			menu.setVisible(true);
			this.dispose(); // Cerramos la ventana de login

		} else {
			JOptionPane.showMessageDialog(this, "Usuario o Contraseña incorrectos.", "Error de acceso", JOptionPane.ERROR_MESSAGE);
		}

        }//GEN-LAST:event_btnIngresarActionPerformed

        private void txtUsuarioFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtUsuarioFocusGained
		if (txtUsuario.getText().equals("Usuario")) {
			txtUsuario.setText("");
		}
        }//GEN-LAST:event_txtUsuarioFocusGained

        private void txtUsuarioFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtUsuarioFocusLost
		if (txtUsuario.getText().trim().isEmpty()) {
			txtUsuario.setText("Usuario");
		}
        }//GEN-LAST:event_txtUsuarioFocusLost

        private void txtPasswordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPasswordFocusGained
		String pass = String.valueOf(txtPassword.getPassword());
		if (pass.equals("123456789")) {
			txtPassword.setText("");
		}
        }//GEN-LAST:event_txtPasswordFocusGained

        private void txtPasswordFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPasswordFocusLost
		String pass = String.valueOf(txtPassword.getPassword());
		if (pass.trim().isEmpty()) {
			txtPassword.setText("123456789");
		}
        }//GEN-LAST:event_txtPasswordFocusLost

        private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed
		btnIngresarActionPerformed(evt);
        }//GEN-LAST:event_txtUsuarioActionPerformed

        private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
		btnIngresarActionPerformed(evt);
        }//GEN-LAST:event_txtPasswordActionPerformed


        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnIngresar;
        private javax.swing.JLabel jLabel1;
        private javax.swing.JPanel jPanel1;
        private javax.swing.JPanel jPanel3;
        private javax.swing.JPasswordField txtPassword;
        private javax.swing.JTextField txtUsuario;
        // End of variables declaration//GEN-END:variables
}
