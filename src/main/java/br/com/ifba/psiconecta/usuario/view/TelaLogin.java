package br.com.ifba.psiconecta.usuario.view;

import br.com.ifba.psiconecta.app.SessaoUsuario;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.controller.PerfilIController;
import br.com.ifba.psiconecta.usuario.controller.UsuarioIController;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import javax.swing.JOptionPane;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class TelaLogin extends javax.swing.JFrame {
    private final UsuarioIController usuarioController;
    private final PerfilIController perfilController;
    private final SessaoUsuario sessao;
    private final ApplicationContext contexto;

    public TelaLogin(UsuarioIController usuarioController, PerfilIController perfilController,
            SessaoUsuario sessao, ApplicationContext contexto) {
        this.usuarioController = usuarioController;
        this.perfilController = perfilController;
        this.sessao = sessao;
        this.contexto = contexto;
        initComponents();
        setLocationRelativeTo(null);

        // o texto "Ainda não tem conta? Cadastra-se" vira um link clicável
        jLabel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                abrirCadastro();
            }
        });
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        logintxt = new javax.swing.JTextField();
        logo = new javax.swing.JLabel();
        senhatxt = new javax.swing.JPasswordField();
        entrarbtn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login Page");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setBackground(new java.awt.Color(0, 0, 0, 80));

        jLabel1.setFont(new java.awt.Font("Tholoth", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("PSIconecta");

        jLabel2.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nome de Usuario");

        jLabel3.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Senha");

        logintxt.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        logintxt.addActionListener(this::logintxtActionPerformed);

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo1.png"))); // NOI18N

        senhatxt.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        senhatxt.addActionListener(this::senhatxtActionPerformed);

        entrarbtn.setBackground(new java.awt.Color(51, 192, 199));
        entrarbtn.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        entrarbtn.setForeground(new java.awt.Color(255, 255, 255));
        entrarbtn.setText("Entrar");
        entrarbtn.addActionListener(this::entrarbtnActionPerformed);

        jLabel4.setFont(new java.awt.Font("Tholoth", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("<html><u>Ainda não tem conta? Cadastra-se</u></html>");

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(176, 176, 176)
                        .addComponent(jLabel1))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(168, 168, 168)
                        .addComponent(jLabel2))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(205, 205, 205)
                        .addComponent(jLabel3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addGap(0, 75, Short.MAX_VALUE)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                        .addComponent(logo)
                        .addGap(144, 144, 144))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(entrarbtn))
                            .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(logintxt, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(senhatxt, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(60, 60, 60))))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addComponent(logo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(logintxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(senhatxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(entrarbtn)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(102, Short.MAX_VALUE))
        );

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 450, 460));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BG.png"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 600));

        setSize(new java.awt.Dimension(1070, 628));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void logintxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logintxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_logintxtActionPerformed

    private void senhatxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_senhatxtActionPerformed
        entrarbtnActionPerformed(evt); 
    }//GEN-LAST:event_senhatxtActionPerformed

    private void entrarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_entrarbtnActionPerformed
        try {
            Usuario usuario = usuarioController.autenticar(logintxt.getText(), new String(senhatxt.getPassword()));
            sessao.setUsuario(usuario);
            sessao.setPaciente(perfilController.buscarPaciente(usuario));
            sessao.setPsicologo(perfilController.buscarPsicologo(usuario));
            entrarNoPerfil();
        } catch (NegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_entrarbtnActionPerformed
    private void entrarNoPerfil() {
        boolean ehPaciente = sessao.getPaciente() != null;
        boolean ehPsicologo = sessao.getPsicologo() != null;
        Class<? extends javax.swing.JFrame> destino;

        if (ehPaciente && ehPsicologo) {
            String[] opcoes = {"Paciente", "Psicólogo"};
            int escolha = JOptionPane.showOptionDialog(this, "Com qual perfil deseja entrar?",
                    "Escolher perfil", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, opcoes, opcoes[0]);
            if (escolha < 0) {
                return;
            }
            destino = (escolha == 0) ? TelaMenuPaciente.class : TelaMenuPsicologo.class;
        } else if (ehPaciente) {
            destino = TelaMenuPaciente.class;
        } else if (ehPsicologo) {
            destino = TelaMenuPsicologo.class;
        } else {
            sessao.limpar();
            throw new NegocioException("Esta conta não possui perfil de paciente nem de psicólogo.");
        }

        logintxt.setText("");
        senhatxt.setText("");
        contexto.getBean(destino).setVisible(true);
        dispose();
    }

    private void abrirCadastro() {
        contexto.getBean(TelaSelecaoPerfil.class).setVisible(true);
        dispose();
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JButton entrarbtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField logintxt;
    private javax.swing.JLabel logo;
    private javax.swing.JPanel panel;
    private javax.swing.JPasswordField senhatxt;
    // End of variables declaration//GEN-END:variables
}
