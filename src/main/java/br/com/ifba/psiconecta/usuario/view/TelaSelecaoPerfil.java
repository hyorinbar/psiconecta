package br.com.ifba.psiconecta.usuario.view;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class TelaSelecaoPerfil extends javax.swing.JFrame {
    
    private final ApplicationContext contexto;

    public TelaSelecaoPerfil(ApplicationContext contexto) {
        this.contexto = contexto;
        initComponents();
        setLocationRelativeTo(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        pacientebtn = new javax.swing.JButton();
        psicologobtn = new javax.swing.JButton();
        voltarbtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(0, 0, 0, 80));

        jLabel1.setFont(new java.awt.Font("Tholoth", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("PSIconecta");

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo1.png"))); // NOI18N

        pacientebtn.setBackground(new java.awt.Color(51, 192, 199));
        pacientebtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        pacientebtn.setForeground(new java.awt.Color(255, 255, 255));
        pacientebtn.setText("Paciente");
        pacientebtn.addActionListener(this::pacientebtnActionPerformed);

        psicologobtn.setBackground(new java.awt.Color(51, 192, 199));
        psicologobtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        psicologobtn.setForeground(new java.awt.Color(255, 255, 255));
        psicologobtn.setText("Psicologo");
        psicologobtn.addActionListener(this::psicologobtnActionPerformed);

        voltarbtn.setBackground(new java.awt.Color(51, 192, 199));
        voltarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        voltarbtn.setForeground(new java.awt.Color(255, 255, 255));
        voltarbtn.setText("Voltar");
        voltarbtn.addActionListener(this::voltarbtnActionPerformed);

        jLabel2.setFont(new java.awt.Font("MesloLGM Nerd Font", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Como você quer se cadastrar?");

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(logo)
                .addGap(144, 144, 144))
            .addGroup(panelLayout.createSequentialGroup()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelLayout.createSequentialGroup()
                            .addGap(176, 176, 176)
                            .addComponent(jLabel1))
                        .addGroup(panelLayout.createSequentialGroup()
                            .addGap(117, 117, 117)
                            .addComponent(pacientebtn)
                            .addGap(36, 36, 36)
                            .addComponent(psicologobtn))
                        .addGroup(panelLayout.createSequentialGroup()
                            .addGap(187, 187, 187)
                            .addComponent(voltarbtn))))
                .addContainerGap(111, Short.MAX_VALUE))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addComponent(logo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addGap(35, 35, 35)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pacientebtn)
                    .addComponent(psicologobtn))
                .addGap(18, 18, 18)
                .addComponent(voltarbtn)
                .addContainerGap(125, Short.MAX_VALUE))
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 450, 460));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        setSize(new java.awt.Dimension(1070, 637));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void pacientebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pacientebtnActionPerformed
        abrirCadastro(false);
    }//GEN-LAST:event_pacientebtnActionPerformed

    private void psicologobtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_psicologobtnActionPerformed
        abrirCadastro(true);
    }//GEN-LAST:event_psicologobtnActionPerformed

    private void voltarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarbtnActionPerformed
        voltarParaLogin();
    }//GEN-LAST:event_voltarbtnActionPerformed

    private void abrirCadastro(boolean psicologo) {
        TelaCadastro tela = contexto.getBean(TelaCadastro.class);
        tela.definirTipo(psicologo);
        tela.setVisible(true);
        dispose();
    }
    
    private void voltarParaLogin() {
        contexto.getBean(TelaLogin.class).setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel logo;
    private javax.swing.JButton pacientebtn;
    private javax.swing.JPanel panel;
    private javax.swing.JButton psicologobtn;
    private javax.swing.JButton voltarbtn;
    // End of variables declaration//GEN-END:variables
}
