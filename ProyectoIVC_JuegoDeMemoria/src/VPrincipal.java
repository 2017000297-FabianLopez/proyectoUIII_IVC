/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author fabia
 */
public class VPrincipal extends javax.swing.JFrame {

    /**
     * Creates new form VPrincipal
     */
    private javax.swing.JButton[] botones = new javax.swing.JButton[16];

private String[] contenidoCartas = {
    "imag1.png", "imag1.png", 
    "imag2.png", "imag2.png", 
    "imag3.png", "imag3.png", 
    "imag4.png", "imag4.png",
    "imag5.png", "imag5.png", 
    "imag6.png", "imag6.png", 
    "imag7.png", "imag7.png", 
    "imag8.png", "imag8.png",
    
};

private javax.swing.JButton primerBoton = null;
private javax.swing.JButton segundoBoton = null;
private String primerValor, segundoValor;

private int paresEncontrados = 0;
private int intentos = 0;
private boolean bloqueado = false;

    public VPrincipal() {
        initComponents();
        // Ajustes de pantalla
        this.setSize(700, 465);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        
        asignarBotonesYEventos();

        mezclarCartas();
    }
    private void asignarBotonesYEventos() {
        // Asignamos tus botones de NetBeans al arreglo
        botones[0] = btn1;   botones[1] = btn2;   botones[2] = btn3;   botones[3] = btn4;
        botones[4] = btn4;   botones[5] = btn5;   botones[6] = btn6;   botones[7] = btn8;
        botones[8] = btn9;   botones[9] = btn10;   botones[10] = btn11; botones[11] = btn12;
        botones[12] = btn13; botones[13] = btn14; botones[14] = btn15; botones[15] = btn16;

        for (int i = 0; i < 16; i++) {
            final int indice = i;
            botones[i].addActionListener(new java.awt.event.ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    seleccionarCarta(indice);
                }
            });
        }
    }
    
    private void seleccionarCarta(int indice) {
    if (bloqueado) return;

    javax.swing.JButton btnSeleccionado = botones[indice];

    // Si ya está deshabilitado o presionó la misma carta dos veces, ignorar
    if (!btnSeleccionado.isEnabled() || btnSeleccionado == primerBoton) return;

    // Cargar y mostrar la imagen
    java.net.URL url = getClass().getResource("/imagenes/" + contenidoCartas[indice]);
    if (url != null) {
        btnSeleccionado.setIcon(new javax.swing.ImageIcon(url));
    }
    btnSeleccionado.setText(""); 

    if (primerBoton == null) {
        // Primera carta seleccionada
        primerBoton = btnSeleccionado;
        primerValor = contenidoCartas[indice];
    } else {
        // Segunda carta seleccionada
        segundoBoton = btnSeleccionado;
        segundoValor = contenidoCartas[indice];

        intentos++;
        lblIntentos.setText("Intentos: " + intentos);

        if (primerValor.equals(segundoValor)) {
            // ¡COINCIDEN! Las dejamos bloqueadas pero mostrando la imagen
            primerBoton.setEnabled(false);
            segundoBoton.setEnabled(false);
            primerBoton = null;
            segundoBoton = null;
            paresEncontrados++;

            if (paresEncontrados == 8) {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "¡Felicidades! Completaste el juego en " + intentos + " intentos.");
            }
        } else {
            // NO COINCIDEN: Guardamos copias LOCALES de los botones antes de limpiar
            bloqueado = true;
            final javax.swing.JButton btn1 = primerBoton;
            final javax.swing.JButton btn2 = segundoBoton;

            // Limpiamos las variables globales de inmediato para evitar errores
            primerBoton = null;
            segundoBoton = null;

            javax.swing.Timer timer = new javax.swing.Timer(1000, new java.awt.event.ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // Usamos btn1 y btn2 para asegurar que limpie LOS BOTONES CORRECTOS
                    btn1.setIcon(null);
                    btn1.setText("?");
                    btn2.setIcon(null);
                    btn2.setText("?");
                    
                    bloqueado = false; // Liberamos para volver a hacer clic
                }
            });
            timer.setRepeats(false);
            timer.start();
        }
    }
} 
    private void mezclarCartas() {
        java.util.List<String> lista = java.util.Arrays.asList(contenidoCartas);
        java.util.Collections.shuffle(lista);
        contenidoCartas = lista.toArray(new String[0]);
    }
private void reiniciarJuego() {
    intentos = 0;
    paresEncontrados = 0;
    primerBoton = null;
    segundoBoton = null;
    bloqueado = false;
    
    lblIntentos.setText("Intentos: 0");
    mezclarCartas();

    // Restaurar absolutamente todos los 16 botones
    for (int i = 0; i < 16; i++) {
        botones[i].setIcon(null);   // Quita la imagen totalmente
        botones[i].setText("?");     // Pone de nuevo el signo
        botones[i].setEnabled(true); // Vuelve a habilitar el botón
    }

    // Forzar a NetBeans y a Java a redibujar la pantalla
    this.revalidate();
    this.repaint();
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        btn1 = new javax.swing.JButton();
        btn2 = new javax.swing.JButton();
        btn3 = new javax.swing.JButton();
        btn4 = new javax.swing.JButton();
        btn5 = new javax.swing.JButton();
        btn6 = new javax.swing.JButton();
        btn7 = new javax.swing.JButton();
        btn8 = new javax.swing.JButton();
        btn9 = new javax.swing.JButton();
        btn10 = new javax.swing.JButton();
        btn11 = new javax.swing.JButton();
        btn12 = new javax.swing.JButton();
        btn13 = new javax.swing.JButton();
        btn14 = new javax.swing.JButton();
        btn15 = new javax.swing.JButton();
        btn16 = new javax.swing.JButton();
        lblIntentos = new javax.swing.JLabel();
        btnReiniciar = new javax.swing.JButton();
        btnReiniciar1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setLayout(new java.awt.GridLayout(4, 4));

        btn1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn1.setText("?");
        jPanel2.add(btn1);

        btn2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn2.setText("?");
        jPanel2.add(btn2);

        btn3.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn3.setText("?");
        jPanel2.add(btn3);

        btn4.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn4.setText("?");
        jPanel2.add(btn4);

        btn5.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn5.setText("?");
        jPanel2.add(btn5);

        btn6.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn6.setText("?");
        jPanel2.add(btn6);

        btn7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn7.setText("?");
        jPanel2.add(btn7);

        btn8.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn8.setText("?");
        jPanel2.add(btn8);

        btn9.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn9.setText("?");
        jPanel2.add(btn9);

        btn10.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn10.setText("?");
        jPanel2.add(btn10);

        btn11.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn11.setText("?");
        jPanel2.add(btn11);

        btn12.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn12.setText("?");
        jPanel2.add(btn12);

        btn13.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn13.setText("?");
        jPanel2.add(btn13);

        btn14.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn14.setText("?");
        jPanel2.add(btn14);

        btn15.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn15.setText("?");
        jPanel2.add(btn15);

        btn16.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btn16.setText("?");
        btn16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn16ActionPerformed(evt);
            }
        });
        jPanel2.add(btn16);

        lblIntentos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblIntentos.setText("Intentos:            0");

        btnReiniciar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnReiniciar.setText("Reiniciar");
        btnReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReiniciarActionPerformed(evt);
            }
        });

        btnReiniciar1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnReiniciar1.setText("Salir");
        btnReiniciar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReiniciar1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(lblIntentos, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(115, 115, 115)
                .addComponent(btnReiniciar)
                .addGap(28, 28, 28)
                .addComponent(btnReiniciar1)
                .addContainerGap(94, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIntentos)
                    .addComponent(btnReiniciar)
                    .addComponent(btnReiniciar1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn16ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn16ActionPerformed

    private void btnReiniciar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciar1ActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btnReiniciar1ActionPerformed

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        // TODO add your handling code here:
        reiniciarJuego();
    }//GEN-LAST:event_btnReiniciarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn1;
    private javax.swing.JButton btn10;
    private javax.swing.JButton btn11;
    private javax.swing.JButton btn12;
    private javax.swing.JButton btn13;
    private javax.swing.JButton btn14;
    private javax.swing.JButton btn15;
    private javax.swing.JButton btn16;
    private javax.swing.JButton btn2;
    private javax.swing.JButton btn3;
    private javax.swing.JButton btn4;
    private javax.swing.JButton btn5;
    private javax.swing.JButton btn6;
    private javax.swing.JButton btn7;
    private javax.swing.JButton btn8;
    private javax.swing.JButton btn9;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnReiniciar1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblIntentos;
    // End of variables declaration//GEN-END:variables
}
