package bioimagen.interfaces;

import javax.swing.table.DefaultTableModel;
import bioimagen.controlador.EstudioDAO;
import bioimagen.modelo.Estudio;
import java.util.List;
import javax.swing.JOptionPane;

public class FormEstudios extends javax.swing.JInternalFrame {

	private int filaSeleccionada;
	private String respuesta;
	private int idEstudio;
	private String nombreEstudio;
	private int opcion;
	private String nombre;
	private String rama;
	private String costoStr;
	private double costo;
	
	public FormEstudios() {
		initComponents();
		cargarTablaEstudios();
	}

	public void cargarTablaEstudios() {

		String[] columnas = {"ID", "Nombre del Estudio", "Rama Médica", "Costo ($)"};//Definimos las columnas que queremos ver en la interfaz

		DefaultTableModel modelo = new DefaultTableModel(null, columnas) {//Creamos un DefaultTableModel bloqueando la edición directa de celdas
			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // Evita que editen el texto dándole doble clic en la tabla
			}
		};

		EstudioDAO dao = new EstudioDAO();//Instanciamos el DAO y obtenemos la lista de estudios de la BD
		List<Estudio> lista = dao.listarEstudios();

		Object[] fila = new Object[4];// Recorremos la lista y creamos un arreglo por cada fila para meterlo al modelo
		for (Estudio est : lista) {
			fila[0] = est.getIdEstudio();
			fila[1] = est.getNombreEstudio();
			fila[2] = est.getRamaEstudio();
			fila[3] = String.format("$%.2f", est.getCostoEstudio()); // Formato de dinero limpio

			modelo.addRow(fila);
		}

		tblEstudios.setModel(modelo);//Le asignamos el modelo lleno a tu componente JTable gráfico
	}

	@SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jScrollPane1 = new javax.swing.JScrollPane();
                tblEstudios = new javax.swing.JTable();
                jPanel1 = new javax.swing.JPanel();
                btnAgregarEstudio = new javax.swing.JButton();

                setClosable(true);
                setIconifiable(true);
                setMaximizable(true);
                setResizable(true);

                tblEstudios.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
                tblEstudios.setModel(new javax.swing.table.DefaultTableModel(
                        new Object [][] {
                                {null, null, null, null},
                                {null, null, null, null},
                                {null, null, null, null},
                                {null, null, null, null}
                        },
                        new String [] {
                                "ID", "Nombre Estudio", "Rama medica", "Costo $$"
                        }
                ));
                tblEstudios.addMouseListener(new java.awt.event.MouseAdapter() {
                        public void mouseClicked(java.awt.event.MouseEvent evt) {
                                tblEstudiosMouseClicked(evt);
                        }
                });
                jScrollPane1.setViewportView(tblEstudios);

                getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);

                btnAgregarEstudio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
                btnAgregarEstudio.setText("Agregar Nuevo Estudio");
                btnAgregarEstudio.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                btnAgregarEstudioActionPerformed(evt);
                        }
                });

                javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
                jPanel1.setLayout(jPanel1Layout);
                jPanel1Layout.setHorizontalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(53, 53, 53)
                                .addComponent(btnAgregarEstudio)
                                .addContainerGap(605, Short.MAX_VALUE))
                );
                jPanel1Layout.setVerticalGroup(
                        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addComponent(btnAgregarEstudio)
                                .addContainerGap(43, Short.MAX_VALUE))
                );

                getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_END);

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void tblEstudiosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEstudiosMouseClicked

		if (evt.getClickCount() == 2) {// Detectamos si el usuario hizo doble click 
			 filaSeleccionada = tblEstudios.getSelectedRow();

			if (filaSeleccionada != -1) {
				//Extraemos los datos de la fila seleccionada
				//Convertimos el ID a Entero (está en la columna 0)
				 idEstudio = Integer.parseInt(tblEstudios.getValueAt(filaSeleccionada, 0).toString());
				 nombreEstudio = tblEstudios.getValueAt(filaSeleccionada, 1).toString();

				//Lanzamos la ventanita emergente para pedir el nuevo precio
				 respuesta = JOptionPane.showInputDialog(this,
					"Modificar precio para:\n" + nombreEstudio + "\n\nIngresa el nuevo costo:",
					"Actualizar Costo",
					JOptionPane.QUESTION_MESSAGE);

				//Si el usuario no canceló la ventana y escribió algo, procesamos
				if (respuesta != null && !respuesta.trim().isEmpty()) {
					try {
						double nuevoCosto = Double.parseDouble(respuesta.trim());

						if (nuevoCosto >= 0) {
							//Llamamos al DAO para actualizar en SQL Server
							EstudioDAO dao = new EstudioDAO();
							if (dao.actualizarCosto(idEstudio, nuevoCosto)) {
								JOptionPane.showMessageDialog(this, "Precio actualizado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
								//Refrescamos la tabla para que se vea el cambio de inmediato
								cargarTablaEstudios();
							} else {
								JOptionPane.showMessageDialog(this, "No se pudo actualizar en la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
							}
						} else {
							JOptionPane.showMessageDialog(this, "El costo no puede ser negativo.", "Error de dato", JOptionPane.WARNING_MESSAGE);
						}

					} catch (NumberFormatException e) {
						JOptionPane.showMessageDialog(this, "Por favor, ingresa un número válido (ejemplo: 450.50).", "Formato incorrecto", JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		}
        }//GEN-LAST:event_tblEstudiosMouseClicked

        private void btnAgregarEstudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEstudioActionPerformed

		javax.swing.JTextField txtNombre = new javax.swing.JTextField(20);
		String[] ramas = {"Rayos X", "Estudios Especiales (RX)", "Ultrasonido", "Estudios Especiales (US)", "Hematología", "Uroanálisis", "Coagulación", "Serología", "Química Clínica", "Inmunología"};
		javax.swing.JComboBox<String> cmbRama = new javax.swing.JComboBox<>(ramas);
		javax.swing.JTextField txtCosto = new javax.swing.JTextField("0.00", 10);

		javax.swing.JPanel panelFormulario = new javax.swing.JPanel(new java.awt.GridLayout(3, 2, 10, 10));
		panelFormulario.add(new javax.swing.JLabel("Nombre del Estudio:"));
		panelFormulario.add(txtNombre);
		panelFormulario.add(new javax.swing.JLabel("Rama Médica:"));
		panelFormulario.add(cmbRama);
		panelFormulario.add(new javax.swing.JLabel("Costo Inicial ($):"));
		panelFormulario.add(txtCosto);

		opcion = JOptionPane.showConfirmDialog(this, panelFormulario,
			"Registrar Nuevo Estudio Médico", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (opcion == JOptionPane.OK_OPTION) {
			 nombre = txtNombre.getText().trim();
			 rama = cmbRama.getSelectedItem().toString();
			 costoStr = txtCosto.getText().trim();

			if (nombre.isEmpty() || costoStr.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
				return;
			}

			if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ]{3}.*")) {
				JOptionPane.showMessageDialog(this, "El nombre del estudio debe comenzar obligatoriamente con al menos 3 letras.", "Nombre inválido", JOptionPane.ERROR_MESSAGE);
				return;
			}

			try {
				 costo = Double.parseDouble(costoStr);

				if (costo <= 0) {
					JOptionPane.showMessageDialog(this, "El costo inicial debe ser un precio estrictamente mayor a $0.00.", "Error de precio", JOptionPane.ERROR_MESSAGE);
					return;
				}

				Estudio nuevoEstudio = new Estudio();
				nuevoEstudio.setNombreEstudio(nombre);
				nuevoEstudio.setRamaEstudio(rama);
				nuevoEstudio.setCostoEstudio(costo);

				EstudioDAO dao = new EstudioDAO();
				if (dao.insertarEstudio(nuevoEstudio)) {
					JOptionPane.showMessageDialog(this, "¡Estudio guardado con éxito!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					cargarTablaEstudios();
				} else {
					JOptionPane.showMessageDialog(this, "Hubo un problema al guardar en la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
				}

			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Por favor, ingresa un costo numérico válido (ejemplo: 250.00).", "Formato inválido", JOptionPane.ERROR_MESSAGE);
			}
		}
        }//GEN-LAST:event_btnAgregarEstudioActionPerformed


        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnAgregarEstudio;
        private javax.swing.JPanel jPanel1;
        private javax.swing.JScrollPane jScrollPane1;
        private javax.swing.JTable tblEstudios;
        // End of variables declaration//GEN-END:variables
}
