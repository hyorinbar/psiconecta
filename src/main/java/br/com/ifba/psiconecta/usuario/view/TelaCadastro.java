package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.controller.PerfilIController;
import br.com.ifba.psiconecta.usuario.entity.Genero;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JOptionPane;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class TelaCadastro extends javax.swing.JFrame {
    
    private static final DateTimeFormatter FORMATO_DATA
            = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final PerfilIController perfilController;
    private final ApplicationContext contexto;

    public TelaCadastro(PerfilIController perfilController, ApplicationContext contexto) {
        this.perfilController = perfilController;
        this.contexto = contexto;
        initComponents();
        setLocationRelativeTo(null);
        generobox.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[]{"FEMININO", "MASCULINO", "OUTRO", "PREFIRO_NAO_INFORMAR"}));
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        logintxt = new javax.swing.JTextField();
        cadastrarbtn = new javax.swing.JButton();
        nometxt = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        dataNascimentotxt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        emailtxt = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cpftxt = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        generobox = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        senhatxt = new javax.swing.JPasswordField();
        confirmaSenhatxt = new javax.swing.JPasswordField();
        jLabel9 = new javax.swing.JLabel();
        voltarbtn = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(0, 0, 0, 80));

        jLabel2.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nome Completo");

        jLabel3.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Nome de Usuario");

        logintxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        logintxt.addActionListener(this::logintxtActionPerformed);

        cadastrarbtn.setBackground(new java.awt.Color(51, 192, 199));
        cadastrarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        cadastrarbtn.setForeground(new java.awt.Color(255, 255, 255));
        cadastrarbtn.setText("Cadastrar");
        cadastrarbtn.addActionListener(this::cadastrarbtnActionPerformed);

        nometxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        nometxt.addActionListener(this::nometxtActionPerformed);

        jLabel4.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("CPF");

        dataNascimentotxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        dataNascimentotxt.addActionListener(this::dataNascimentotxtActionPerformed);

        jLabel5.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("E-mail");

        emailtxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        emailtxt.addActionListener(this::emailtxtActionPerformed);

        jLabel6.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Data de Nascimento");

        cpftxt.setFont(new java.awt.Font("Tholoth", 0, 14)); // NOI18N
        cpftxt.addActionListener(this::cpftxtActionPerformed);

        jLabel7.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Gênero");

        generobox.setBackground(new java.awt.Color(92, 225, 230));
        generobox.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        generobox.setForeground(new java.awt.Color(255, 255, 255));
        generobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        generobox.addActionListener(this::generoboxActionPerformed);

        jLabel8.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Senha");

        senhatxt.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        senhatxt.addActionListener(this::senhatxtActionPerformed);

        confirmaSenhatxt.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        confirmaSenhatxt.addActionListener(this::confirmaSenhatxtActionPerformed);

        jLabel9.setFont(new java.awt.Font("Tholoth", 1, 16)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Confirmar Senha");

        voltarbtn.setBackground(new java.awt.Color(51, 192, 199));
        voltarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        voltarbtn.setForeground(new java.awt.Color(255, 255, 255));
        voltarbtn.setText("Voltar");
        voltarbtn.addActionListener(this::voltarbtnActionPerformed);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(panelLayout.createSequentialGroup()
                                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel2))
                                .addGap(70, 70, 70)
                                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(nometxt, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cpftxt, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(dataNascimentotxt, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(emailtxt, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(logintxt, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(generobox, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(senhatxt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(confirmaSenhatxt, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(212, 212, 212)
                        .addComponent(voltarbtn)
                        .addGap(55, 55, 55)
                        .addComponent(cadastrarbtn)))
                .addGap(61, 61, 61))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(nometxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cpftxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(dataNascimentotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(generobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(logintxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(emailtxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(senhatxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(confirmaSenhatxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cadastrarbtn)
                    .addComponent(voltarbtn))
                .addGap(42, 42, 42))
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 70, 620, 450));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        setSize(new java.awt.Dimension(1070, 629));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void logintxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logintxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_logintxtActionPerformed

    private void nometxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nometxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nometxtActionPerformed

    private void dataNascimentotxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dataNascimentotxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dataNascimentotxtActionPerformed

    private void emailtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailtxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailtxtActionPerformed

    private void cpftxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cpftxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cpftxtActionPerformed

    private void generoboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generoboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_generoboxActionPerformed

    private void senhatxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_senhatxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_senhatxtActionPerformed

    private void confirmaSenhatxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmaSenhatxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_confirmaSenhatxtActionPerformed

    private void cadastrarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarbtnActionPerformed
        try {
            String senha = new String(senhatxt.getPassword());
            if (!senha.equals(new String(confirmaSenhatxt.getPassword()))) {
                throw new NegocioException("A confirmação da senha não confere.");
            }

            Usuario usuario = new Usuario();
            usuario.setNome(nometxt.getText());
            usuario.setCpf(cpftxt.getText());
            usuario.setDataNascimento(lerData());
            usuario.setGenero(Genero.valueOf((String) generobox.getSelectedItem()));
            usuario.setEmail(emailtxt.getText());
            usuario.setLogin(logintxt.getText());
            usuario.setSenha(senha);

            if (cadastroDePsicologo) {
                String crp = JOptionPane.showInputDialog(this, "Informe seu CRP (formato 00/00000):",
                        "CRP", JOptionPane.QUESTION_MESSAGE);
                if (crp == null) {
                    return;
                }
                perfilController.cadastrarPsicologo(usuario, crp);
            } else {
                perfilController.cadastrarPaciente(usuario);
            }

            JOptionPane.showMessageDialog(this, "Cadastro realizado! Faça login para entrar.");
            voltarParaLogin();
        } catch (NegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_cadastrarbtnActionPerformed

    private void voltarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarbtnActionPerformed
        voltarParaSelecao();
    }//GEN-LAST:event_voltarbtnActionPerformed
    private LocalDate lerData() {
        String texto = dataNascimentotxt.getText().trim();
        if (texto.isEmpty()) {
            return null; // o Service avisa "Informe a data de nascimento."
        }
        try {
            return LocalDate.parse(texto, FORMATO_DATA);
        } catch (DateTimeParseException e) {
            throw new NegocioException("Data inválida. Use dd/mm/aaaa.");
        }
    }

    private void limparCampos() {
        nometxt.setText("");
        cpftxt.setText("");
        dataNascimentotxt.setText("");
        emailtxt.setText("");
        logintxt.setText("");
        senhatxt.setText("");
        confirmaSenhatxt.setText("");
        generobox.setSelectedIndex(0);
    }

    private void voltarParaLogin() {
        limparCampos();
        contexto.getBean(TelaLogin.class).setVisible(true);
        dispose();
    }

    private void voltarParaSelecao() {
        limparCampos();
        contexto.getBean(TelaSelecaoPerfil.class).setVisible(true);
        dispose();
    }
    
    private boolean cadastroDePsicologo;

    public void definirTipo(boolean psicologo) {
        this.cadastroDePsicologo = psicologo;
        setTitle(psicologo ? "Cadastro de Psicólogo" : "Cadastro de Paciente");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JButton cadastrarbtn;
    private javax.swing.JPasswordField confirmaSenhatxt;
    private javax.swing.JTextField cpftxt;
    private javax.swing.JTextField dataNascimentotxt;
    private javax.swing.JTextField emailtxt;
    private javax.swing.JComboBox<String> generobox;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField logintxt;
    private javax.swing.JTextField nometxt;
    private javax.swing.JPanel panel;
    private javax.swing.JPasswordField senhatxt;
    private javax.swing.JButton voltarbtn;
    // End of variables declaration//GEN-END:variables
}
